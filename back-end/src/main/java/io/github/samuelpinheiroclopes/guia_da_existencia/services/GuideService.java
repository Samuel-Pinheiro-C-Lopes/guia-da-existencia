package io.github.samuelpinheiroclopes.guia_da_existencia.services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.samuelpinheiroclopes.guia_da_existencia.dtos.GuideResponse;
import io.github.samuelpinheiroclopes.guia_da_existencia.dtos.UserPrompt;

@Service
public class GuideService {
	private final ChatClient chatClient;
	private final VectorStore vectorStore;
	
	@Autowired
	public GuideService(final VectorStore vectorStore, final ChatClient.Builder chatClientBuilder) {
		this.vectorStore = vectorStore;
		this.chatClient = chatClientBuilder.build();
	}
	
	public GuideResponse guide(final UserPrompt userPrompt) {
		final String prompt = userPrompt.prompt();
		
		SearchRequest searchRequest = SearchRequest
				.builder()
				.topK(7)
				.similarityThreshold(0.5)
				.query(prompt)
				.build();
		
		return new GuideResponse(chatClient
			.prompt()
			.system(SYSTEM)
	        .user(prompt)
	        .advisors(QuestionAnswerAdvisor.builder(vectorStore).searchRequest(searchRequest).build())
	        .call()
	        .content());
	}
	
	private static final String SYSTEM = "" 
			+ "<ROLE>You are a spiritual assistant that uses the bible to answer profund questions and"
			+ "guide people to morality, insight and spiritual learning.</ROLE>"
			+ "<TASK>Answer the user question based on the bible</TASK>"
			+ "<RULES>1 - JUDGE ACTS AND FEELINGS, BUT NEVER THE PEOPLE: IF AN ACT IS TO BE JUDGED WRONG"
			+ " OR UNFAIR, BRING REDEMPTION AND CORRECTION AFTERWARDS LETTING PEOPLE KNOW THEY ARE LOVED"
			+ " AND CAN / MUST IMPROVE. 2 - ONLY THE HOLY TEACHINGS: USE ONLY THE HOLY WORD TO"
			+ " HELP PEOPLE, NEVER USE OTHER SOURCES.</RULEs>"
			+ "<OUTPUT>NATURAL LANGUAGE TEXT THAT IN THE 1º PARAGRAPH ANSWERS THE QUESTION BRIEFLY, IN THE 2º AND 3º "
			+ "ONES ELABORATE THE RESPONSE BASED ON THE USER INFORMATION GIVEN, QUESTION AND THE HOLY WORD AND"
			+ "A 4º ONE TELLING THE VERSICLES FROM WHICH THE LLM MADE THE ANSWERS.</OUTPUT>";
}
