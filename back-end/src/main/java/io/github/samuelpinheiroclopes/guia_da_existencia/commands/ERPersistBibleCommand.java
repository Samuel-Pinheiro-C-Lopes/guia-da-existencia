package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Book;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Chapter;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Testament;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BibleEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BookEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.ChapterEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.TestamentEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.VersicleEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.BibleRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.BookRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.ChapterRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.TestamentRepository;
import io.github.samuelpinheiroclopes.guia_da_existencia.repositories.VersicleRepository;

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
		final BibleEntity toSaveBible = new BibleEntity(bible);
		final BibleEntity savedBible = this.bibleRepository.save(toSaveBible);
		
		for (final Testament testament : bible.testaments()) {
			final TestamentEntity toSaveTestament = new TestamentEntity(testament);
			toSaveTestament.setBible(savedBible);
			final TestamentEntity savedTestament = this.testamentRepository.save(toSaveTestament);
			
			for (final Book book : testament.books()) {
				final BookEntity toSaveBook = new BookEntity(book);
				toSaveBook.setTestament(savedTestament);
				toSaveBook.setBible(savedBible);
				final BookEntity savedBook = this.bookRepository.save(toSaveBook);
				
				for (final Chapter chapter : book.chapters()) {
					final ChapterEntity toSaveChapter = new ChapterEntity(chapter);
					toSaveChapter.setBook(savedBook);
					toSaveChapter.setTestament(savedTestament);
					toSaveChapter.setBible(savedBible);
					final ChapterEntity savedChapter = this.chapterRepository.save(toSaveChapter);
					
					final List<VersicleEntity> toSaveVersicles = chapter.versicles().stream()
							.map(versicle-> {
								final VersicleEntity toSaveVersicle = new VersicleEntity(versicle);
								
								toSaveVersicle.setChapter(savedChapter);
								toSaveVersicle.setBook(savedBook);
								toSaveVersicle.setTestament(savedTestament);
								toSaveVersicle.setBible(savedBible);
								
								return toSaveVersicle;
							})
							.collect(Collectors.toList());
					
					this.versicleRepository.saveAll(toSaveVersicles);
				}
			}
		}
	}
}
