package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Book;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Chapter;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Testament;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BIBLE;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BOOK;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.CHAPTER;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.TESTAMENT;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.VERSICLE;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.BibleRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.BookRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.ChapterRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.TestamentRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.VersicleRepository;
import jakarta.transaction.Transactional;

@Service
public class ERPersistBibleCommand {
	private final BibleRepository bibleRepository;
	private final BookRepository bookRepository;
	private final ChapterRepository chapterRepository;
	private final TestamentRepository testamentRepository;
	private final VersicleRepository versicleRepository;
	
	@Autowired
	public ERPersistBibleCommand(
		final BibleRepository bibleRepository,
		final BookRepository bookRepository,
		final ChapterRepository chapterRepository,
		final TestamentRepository testamentRepository,
		final VersicleRepository versicleRepository
	) {
		this.bibleRepository = bibleRepository;
		this.bookRepository = bookRepository;
		this.chapterRepository = chapterRepository;
		this.testamentRepository = testamentRepository;
		this.versicleRepository = versicleRepository;
	}
	
	@Transactional
	public void persist(final Bible bible) {
		final BIBLE toSaveBible = new BIBLE(bible);
		this.bibleRepository.save(toSaveBible);
		
		for (final Testament testament : bible.testaments()) {
			final TESTAMENT toSaveTestament = new TESTAMENT(testament);
			this.testamentRepository.save(toSaveTestament);
			
			for (final Book book : testament.books()) {
				final BOOK toSaveBook = new BOOK(book);
				this.bookRepository.save(toSaveBook);
				
				for (final Chapter chapter : book.chapters()) {
					final CHAPTER toSaveChapter = new CHAPTER(chapter);
					this.chapterRepository.save(toSaveChapter);
					
					final List<VERSICLE> toSaveVersicles = chapter.versicles().stream()
							.map(versicle -> new VERSICLE(versicle))
							.collect(Collectors.toList());
					
					this.versicleRepository.saveAll(toSaveVersicles);
				}
			}
		}
	}
}
