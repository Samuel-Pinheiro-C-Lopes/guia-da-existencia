package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import java.io.File;
import java.io.IOException;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;

@Service
public class ExportBibleCommand {
	public static final String OUTPUT_BASE_PATH = "src/main/resources";
	
	public String export(final Bible bible) throws IOException {
		final ObjectMapper mapper = new ObjectMapper();
		
		mapper.enable(SerializationFeature.INDENT_OUTPUT);
		
		File outputFile = new File(OUTPUT_BASE_PATH + "/" + bible.codBible() + ".json");
		
		mapper.writeValue(outputFile, bible);
		
		return outputFile.getPath();
	}
}
