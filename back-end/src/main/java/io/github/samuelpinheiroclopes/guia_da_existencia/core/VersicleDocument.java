package io.github.samuelpinheiroclopes.guia_da_existencia.core;

import java.util.Map;
import java.util.UUID;

import org.springframework.ai.document.Document;

public record VersicleDocument(Versicle versicle, Versicle lastVersicle, Versicle nextVersicle) {
	public VersicleDocument(Versicle versicle) {
		this(versicle, null, null);
	}
	
	public Document toDocument() {
		return new Document(
		    this.getFormattedId(this.versicle()), 
			this.versicle().text(), 
			this.getMeta()
		);
	}
	
	private Map<String, Object> getMeta() {
		return Map.of(
			"bible", versicle().codBible(),
			"testament", versicle().codTestament(),
			"book", versicle().codBook(),
			"chapter", versicle().codChapter(),
			"versicle", versicle().codVersicle(),
			"next_versicle_id", this.getFormattedId(nextVersicle()),
			"last_versicle_id", this.getFormattedId(lastVersicle())
		);
	}
	
	private String getFormattedId(final Versicle versicle) {
		if (versicle == null)
			return "";
		
		return UUID.nameUUIDFromBytes(String.format(
			"%s_%s_%s_%s_%s", 
			versicle.codBible(),
			versicle.codTestament(), 
			versicle.codBook(),
			versicle.codChapter(), 
			versicle.codVersicle()
		).getBytes()).toString(); 
	}
}