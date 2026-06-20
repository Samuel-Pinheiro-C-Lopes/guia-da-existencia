package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class BibliaPastorilFetchCommand {

    private static final Logger log = LoggerFactory.getLogger(BibliaPastorilFetchCommand.class);
    
    private static final String API_TESTAMENTOS = "https://biblia.paulus.com.br/api/v1/testaments?bible=biblia-pastoral";
    private static final String API_CAPITULOS_BASE = "https://biblia.paulus.com.br/api/v1/chapters?bible=biblia-pastoral&book=";
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    /*
    * Passo a passo:
    * 1. conecta com a URL e obtém as duas divs ".col-lg-6.col-md-6.col-sm-12"
    * para cada um:
    * 1.1. Obtém o <a> filho dessa div e obtém a sua url de testamento,
    * 1.2. Obtém os <ul ".info-books-parent"> de <div "container-info-books.container-box-shadow"> de dentro dessa div
    * 1.3. para cada <ul ".infor-books-parent">
    * 1.3.1. pegar <a ".link"> de <li ".book-group-name"> dessa ul para obter
    * nome dos conjuntos de livros e urls
    * 1.3.2. pegar os <a "link"> de <li> de <ul ".info-books-children"> para obter os links de cada livro
    * - nesse ponto, há os links de todos os livros - notas dos livros -, conjuntos de livros - notas de conjuntos
    * de livros - e testamento - nota do testamento.
    * 1.4. acessa o link do testamento.
    * 1.5. Gera o id, pega o nome de <span class="title-content"> dentro de <h4 class="container-content-title.card-title">,
    * 1.6. e, dentro de <div ".card-body.container-content-component.container-box-shadow">, pega o conteúdo de <span ".title-content">
    * de <h4 ".container-content-title.card-title"> e todos os <p ".texto-intro"> e <p ".textp-intro2"> dentro de <div "#suspended-menu-area">
    * 1.7. tenta fazer os passos 1.4. - 1.6 para os conjuntos de livros e livros
    * - nesse ponto, se o padrão de html for seguido nas notas de livros, conjuntos de livros e testamentos, teremos todas essas entidades
    * - e notas desses.
    * 1.8. em cada nota de livro, ir até <div ".container-additional-content"> e <div ".aditional-information">, e para cada div, pegar <a ".itens-link"> para os hrefs dos capítulos do livro.
    * 1.9. para cada livro...
    * 1.9.1. numero do capítulo é o último na url "/9" por exemplo ou "/10".
    * 1.9.2. pegar todos os <span "bold-it"> como perícopes e "versicle-x" como versículos,
    * os enumerando de acordo e associando a perícope até uma outra surgir. Sempre verificando se
    * há um bold-it logo em sequência para agregar nomes de pericopes fragmentadas.
    *
    * */

    // ==========================================================
    // ESTRUTURA DO ARQUIVO FINAL JSON (OUTPUT)
    // ==========================================================
    public record SaidaBiblia(List<SaidaTestamento> testamentos) {}
    public record SaidaTestamento(String nome, String introducao, List<SaidaLivro> livros) {}
    public record SaidaLivro(String nome, String sigla, String conjunto, String introducao, List<SaidaCapitulo> capitulos) {}
    public record SaidaCapitulo(Integer numero, List<SaidaPericope> pericopes) {}
    public record SaidaPericope(String titulo, List<SaidaVersiculo> versiculos) {}
    public record SaidaVersiculo(String numero, String texto) {}

    // ==========================================================
    // DTOs PARA CONSUMIR A API DA PAULUS
    // ==========================================================
    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PaulusApiResponse(List<PaulusTestament> data) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PaulusTestament(Long id, String name, String introduction, List<PaulusCategory> parent, List<PaulusBook> children) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PaulusCategory(Long id, String name) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PaulusBook(Long id, @JsonProperty("parent_id") Long parentId, String name, String abbreviation, Integer order) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PaulusChapterResponse(List<PaulusChapter> data) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PaulusChapter(Long id, Integer chapter, String book, PaulusView view) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    private record PaulusView(String paragraph) {}

    // ==========================================================
    // 1. MOTOR DE EXTRAÇÃO PRINCIPAL (RAIZ)
    // ==========================================================
    public void iniciarScraping() {
        log.info("Iniciando consumo das APIs da Bíblia Pastoral...");
        List<SaidaTestamento> testamentosOutput = new ArrayList<>();

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", USER_AGENT);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<PaulusApiResponse> response = restTemplate.exchange(
                    API_TESTAMENTOS, HttpMethod.GET, entity, PaulusApiResponse.class
            );

            if (response.getBody() == null || response.getBody().data() == null) return;

            for (PaulusTestament testamentoApi : response.getBody().data()) {
                log.info("Processando Testamento: {}", testamentoApi.name().toUpperCase());
                
                String introTestamento = Jsoup.parse(testamentoApi.introduction()).text();
                List<SaidaLivro> livrosOutput = new ArrayList<>();

                for (PaulusBook livroApi : testamentoApi.children()) {
                    String nomeConjunto = encontrarNomeConjunto(testamentoApi.parent(), livroApi.parentId());
                    log.info("  -> Baixando Livro: {}", livroApi.name());
                    
                    // Busca os capítulos e retorna o objeto do livro montado
                    SaidaLivro livroPreenchido = buscarCapitulosDoLivro(livroApi, nomeConjunto);
                    if (livroPreenchido != null) {
                        livrosOutput.add(livroPreenchido);
                    }
                }
                
                testamentosOutput.add(new SaidaTestamento(testamentoApi.name(), introTestamento, livrosOutput));
            }

            // GERAÇÃO DO ARQUIVO JSON
            SaidaBiblia bibliaCompleta = new SaidaBiblia(testamentosOutput);
            File arquivoSaida = new File("biblia_pastoral.json");
            
            log.info("==================================================");
            log.info("Salvando todos os dados no arquivo: {}", arquivoSaida.getAbsolutePath());
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(arquivoSaida, bibliaCompleta);
            log.info("Arquivo JSON gerado com sucesso!");
            log.info("==================================================");

        } catch (Exception e) {
            log.error("Erro fatal na extração", e);
        }
    }

    private String encontrarNomeConjunto(List<PaulusCategory> conjuntos, Long parentId) {
        if (conjuntos == null || parentId == null || parentId == 0) return "SEM CONJUNTO";
        return conjuntos.stream()
                .filter(c -> c.id().equals(parentId))
                .map(PaulusCategory::name)
                .findFirst()
                .orElse("CONJUNTO DESCONHECIDO");
    }

    // ==========================================================
    // 2. BUSCA DE CAPÍTULOS POR LIVRO
    // ==========================================================
    private SaidaLivro buscarCapitulosDoLivro(PaulusBook livroApi, String nomeConjunto) {
        String urlCapitulos = API_CAPITULOS_BASE + livroApi.id();
        String introLivro = "";
        List<SaidaCapitulo> capitulosOutput = new ArrayList<>();

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", USER_AGENT);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<PaulusChapterResponse> response = restTemplate.exchange(
                    urlCapitulos, HttpMethod.GET, entity, PaulusChapterResponse.class
            );

            if (response.getBody() == null || response.getBody().data() == null) return null;

            for (PaulusChapter capituloApi : response.getBody().data()) {
                String htmlDoCapitulo = capituloApi.view() != null ? capituloApi.view().paragraph() : "";
                if (htmlDoCapitulo == null || htmlDoCapitulo.isEmpty()) continue;

                if (capituloApi.chapter() == 0) {
                    introLivro = Jsoup.parse(htmlDoCapitulo).text();
                } else {
                    Document docJsoup = Jsoup.parseBodyFragment(htmlDoCapitulo);
                    List<SaidaPericope> pericopes = extrairPericopesEVersiculos(docJsoup);
                    capitulosOutput.add(new SaidaCapitulo(capituloApi.chapter(), pericopes));
                }
            }
            
            Thread.sleep(1000); // Pausa educada para a API
            
            return new SaidaLivro(livroApi.name(), livroApi.abbreviation(), nomeConjunto, introLivro, capitulosOutput);

        } catch (Exception e) {
            log.error("Erro ao buscar capítulos do livro ID " + livroApi.id(), e);
            return null;
        }
    }

    // ==========================================================
    // 3. PARSER ROBUSTO DE PERÍCOPES E VERSÍCULOS
    // ==========================================================
    private List<SaidaPericope> extrairPericopesEVersiculos(Document docJsoup) {
        List<SaidaPericope> pericopesOutput = new ArrayList<>();
        
        String pericopeAtual = "Sem Título"; // Algumas partes do texto iniciam sem um título de perícope
        List<SaidaVersiculo> versiculosAgrupados = new ArrayList<>();
        
        Elements paragrafos = docJsoup.select("p");

        for (Element paragrafo : paragrafos) {
            StringBuilder tituloEmConstrucao = new StringBuilder();
            boolean lendoTitulo = false;

            for (Element filho : paragrafo.children()) {
                
                // 3.1 Agrega Títulos
                if (filho.tagName().equals("span") && filho.hasClass("bold-it")) {
                    tituloEmConstrucao.append(filho.text());
                    lendoTitulo = true;
                } 
                else {
                    if (lendoTitulo) {
                        String nomePericope = tituloEmConstrucao.toString().replace("—", "").trim();
                        if (!nomePericope.isEmpty()) {
                            // Se já havia versículos guardados na perícope anterior, empacota eles
                            if (!versiculosAgrupados.isEmpty()) {
                                pericopesOutput.add(new SaidaPericope(pericopeAtual, new ArrayList<>(versiculosAgrupados)));
                                versiculosAgrupados.clear();
                            }
                            pericopeAtual = nomePericope;
                        }
                        tituloEmConstrucao.setLength(0); 
                        lendoTitulo = false;
                    }

                    // 3.2 Extrai Versículos
                    if (filho.tagName().equals("span") && filho.id().startsWith("versicle-")) {
                        String numeroVersiculo = filho.id().replace("versicle-", "").trim();
                        
                        Element tagNumeroInterno = filho.selectFirst(".versicle-number");
                        if (tagNumeroInterno != null) tagNumeroInterno.remove(); 
                        
                        String textoVersiculo = filho.text().trim();
                        if (!textoVersiculo.isEmpty()) {
                            versiculosAgrupados.add(new SaidaVersiculo(numeroVersiculo, textoVersiculo));
                        }
                    }
                }
            }
        }
        
        // Empacota a última perícope lida do capítulo
        if (!versiculosAgrupados.isEmpty()) {
            pericopesOutput.add(new SaidaPericope(pericopeAtual, versiculosAgrupados));
        }

        return pericopesOutput;
    }
}