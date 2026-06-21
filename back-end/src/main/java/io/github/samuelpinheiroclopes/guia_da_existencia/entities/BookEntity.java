package io.github.samuelpinheiroclopes.guia_da_existencia.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.List;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Book;

@Entity
@Table(name = "BOOK")
@IdClass(BookEntity.BookId.class)
public class BookEntity {
	public record BookId(String codBook, String codBible) implements Serializable {}
	
	@Id
	@Column(nullable = false, name = "COD_BOOK", columnDefinition = "VARCHAR(100)")
	private String codBook;
	@Id
	@Column(name = "COD_BIBLE", nullable = false)
	private String codBible;
	@Column(name = "COD_TESTAMENT", nullable = false)
	private String codTestament;

	@ManyToOne
	@JoinColumn(name = "COD_BIBLE", updatable = false, insertable = false)
	private BibleEntity bible;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_TESTAMENT", referencedColumnName = "COD_TESTAMENT", updatable = false, insertable = false),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", updatable = false, insertable = false)
	})
	private TestamentEntity testament;
	@OneToMany(mappedBy = "book")
	private List<ChapterEntity> chapters;
	@Column(nullable = false, columnDefinition = "VARCHAR(100)")
	private String title;
	
	public BookEntity() {}
	
	public BookEntity(final String codBook, final String codBible) {
		this.codBook = codBook;
		this.bible = new BibleEntity(codBible);
	}
	
	public BookEntity(final Book book) {
		this.title = book.title();
		this.codBook = book.codBook();
		this.testament = new TestamentEntity(book.codTestament(), book.codBible());
		this.bible = new BibleEntity(book.codBible());
	}

	public String getCodBook() {
		return codBook;
	}

	public void setCodBook(String codBook) {
		this.codBook = codBook;
	}

	public BibleEntity getBible() {
		return bible;
	}

	public void setBible(BibleEntity bible) {
		this.bible = bible;
		
		if (bible != null)
			this.codBible = bible.getCodBible();
	}

	public TestamentEntity getTestament() {
		return testament;
	}

	public void setTestament(TestamentEntity testament) {
		this.testament = testament;
		
		if (testament != null)
			this.codTestament = testament.getCodTestament();
	}

	public List<ChapterEntity> getChapters() {
		return chapters;
	}

	public void setChapters(List<ChapterEntity> chapters) {
		this.chapters = chapters;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
}
