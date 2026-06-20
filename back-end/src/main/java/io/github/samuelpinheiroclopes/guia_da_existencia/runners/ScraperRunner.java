package io.github.samuelpinheiroclopes.guia_da_existencia.runners;

import io.github.samuelpinheiroclopes.guia_da_existencia.commands.BibliaPastorilFetchCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "run.scraper", havingValue = "true")
public class ScraperRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(ScraperRunner.class);
    
    // Injetamos a sua classe de scraping aqui
    private final BibliaPastorilFetchCommand fetchCommand;

    public ScraperRunner(BibliaPastorilFetchCommand fetchCommand) {
        this.fetchCommand = fetchCommand;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("==================================================");
        log.info(" INICIANDO ROTINA DE EXTRAÇÃO DA BÍBLIA PASTORAL  ");
        log.info("==================================================");
        
        // Dispara o método principal do seu serviço
        fetchCommand.iniciarScraping();
        
        log.info("==================================================");
        log.info(" ROTINA DE EXTRAÇÃO FINALIZADA                    ");
        log.info("==================================================");
    }
}