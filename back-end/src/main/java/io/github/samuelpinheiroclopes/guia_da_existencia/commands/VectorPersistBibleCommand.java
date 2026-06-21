package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Book;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Chapter;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Testament;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Versicle;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.VersicleDocument;

@Service
public class VectorPersistBibleCommand {
	
	private final VectorStore vectorStore;
	
	@Autowired
	public VectorPersistBibleCommand(final VectorStore vectorStore) {
		this.vectorStore = vectorStore;
	}
	
	public void persist(final Bible bible) {
		List<Document> documents = new ArrayList<Document>();
		
		for (final Testament testament : bible.testaments()) {
			for (final Book book : testament.books()) {
				for (final Chapter chapter : book.chapters()) {
					for (int i = 0; i < chapter.versicles().size(); i++) {
						final Versicle versicle = chapter.versicles().get(i);
						final Versicle lastVersicle = i > 0 ? chapter.versicles().get(i - 1) : null;
						final Versicle nextVersicle = i < chapter.versicles().size() - 1 ? chapter.versicles().get(i + 1) : null;
						
						final VersicleDocument versicleDocument = new VersicleDocument(versicle, lastVersicle, nextVersicle);
						
						documents.add(versicleDocument.toDocument());
						
						if (documents.size() == 100) {
							this.vectorStore.add(documents);
							documents.clear();
						}
					}
				}				
			}
		}
		
		if (!documents.isEmpty())
			this.vectorStore.add(documents);
	}
}
