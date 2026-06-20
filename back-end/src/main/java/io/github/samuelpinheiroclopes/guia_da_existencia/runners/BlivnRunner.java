package io.github.samuelpinheiroclopes.guia_da_existencia.runners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import io.github.samuelpinheiroclopes.guia_da_existencia.commands.BlivN4ReadCommand;
import io.github.samuelpinheiroclopes.guia_da_existencia.commands.BlivTRReadCommand;
import io.github.samuelpinheiroclopes.guia_da_existencia.commands.ExportBibleCommand;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;

@Component
@ConditionalOnProperty(name = "run.blivn", havingValue = "true")
public class BlivnRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(ScraperRunner.class);
    
    // Injetamos a sua classe de scraping aqui
    private final BlivN4ReadCommand blivN4ReadCommand;
    private final BlivTRReadCommand blivTRReadCommand;
    private final ExportBibleCommand exportBibleCommand;
    
    public BlivnRunner(BlivN4ReadCommand fetchCommand, BlivTRReadCommand blivTRReadCommand, ExportBibleCommand exportBibleCommand) {
        this.blivN4ReadCommand = fetchCommand;
        this.blivTRReadCommand = blivTRReadCommand;
        this.exportBibleCommand = exportBibleCommand;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("==================================================");
        log.info(" INICIANDO ROTINA DE EXTRAÇÃO DA BÍBLIA  ");
        log.info("==================================================");
        
        // Dispara o método principal do seu serviço
        final Bible bibliaN4 = blivN4ReadCommand.read();
        final Bible bibliaTR = blivTRReadCommand.read();
        this.exportBibleCommand.export(bibliaN4);
        this.exportBibleCommand.export(bibliaTR);
        
        log.info("==================================================");
        log.info(" ROTINA DE EXTRAÇÃO FINALIZADA                    ");
        log.info("==================================================");
    }
}