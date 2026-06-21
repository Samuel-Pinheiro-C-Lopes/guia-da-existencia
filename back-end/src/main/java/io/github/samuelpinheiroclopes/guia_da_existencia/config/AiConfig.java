	package io.github.samuelpinheiroclopes.guia_da_existencia.config;
	
	import org.springframework.ai.embedding.EmbeddingModel;
	//import org.springframework.ai.google.genai.GoogleGenAiEmbeddingConnectionDetails;
	//import org.springframework.ai.google.genai.text.GoogleGenAiTextEmbeddingModel;
	//import org.springframework.ai.google.genai.text.GoogleGenAiTextEmbeddingOptions;
	import org.springframework.beans.factory.annotation.Value;
	import org.springframework.context.annotation.Bean;
	import org.springframework.context.annotation.Configuration;
	
	// @Configuration
	public class AiConfig {
	/*
	    @Value("${spring.ai.google.genai.api-key}")
	    private String apiKey;
	    @Value("${spring.ai.google.genai.embedding.options.model}")
	    private String embeddingModel;
	    
	    @Bean
	    public EmbeddingModel embeddingModel() {
	
	        var connectionDetails =
	                GoogleGenAiEmbeddingConnectionDetails.builder()
	                        .apiKey(apiKey)
	                        .build();
	
	        var options =
	                GoogleGenAiTextEmbeddingOptions.builder()
	                        .model(embeddingModel)
	                        .dimensions(768)
	                        .build();
	
	        return new GoogleGenAiTextEmbeddingModel(
	                connectionDetails,
	                options
	        );
	    }*/
	}