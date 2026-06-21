package io.github.samuelpinheiroclopes.guia_da_existencia.entities;

import java.io.Serializable;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Versicle;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "VERSICLE")
@IdClass(VersicleEntity.VersicleId.class)
public class VersicleEntity {
	public record VersicleId(String codVersicle, String codBible) implements Serializable {}
	
	@Id
	@Column(columnDefinition = "VARCHAR(20)", name = "COD_VERSICLE", unique = false)
	private String codVersicle;
	@Id
	@Column(name = "COD_BIBLE", nullable = false)
	private String codBible;
	@Column(name = "COD_BOOK", nullable = false)
	private String codBook;
	@Column(name = "COD_TESTAMENT", nullable = false)
	private String codTestament;
	@Column(name = "COD_CHAPTER", nullable = false)
	private String codChapter;
	
	@ManyToOne
	@JoinColumn(name = "COD_BIBLE", insertable = false, updatable = false)
	private BibleEntity bible;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_CHAPTER", referencedColumnName = "COD_CHAPTER", insertable = false, updatable = false),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private ChapterEntity chapter;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_BOOK", referencedColumnName = "COD_BOOK", insertable = false, updatable = false),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private BookEntity book;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name="COD_TESTAMENT", referencedColumnName = "COD_TESTAMENT", insertable = false, updatable = false),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private TestamentEntity testament;
	@Column(nullable = false, columnDefinition = "TEXT")
	private String text;
	
	public VersicleEntity() { }
	
	public VersicleEntity(final Versicle versicle) {
		this.codVersicle = versicle.codVersicle();
		this.codBible = versicle.codBible();
		this.bible = new BibleEntity(versicle.codBible());
		this.codChapter = versicle.codChapter();
		this.chapter = new ChapterEntity(versicle.codChapter(), versicle.codBible());
		this.codTestament = versicle.codTestament();
		this.testament = new TestamentEntity(versicle.codTestament(), versicle.codBible());
		this.codBook = versicle.codBook();
		this.book = new BookEntity(versicle.codBook(), versicle.codBible());
		this.text = versicle.text();
	}

	public String getCodVersicle() {
		return codVersicle;
	}

	public void setCodVersicle(String codVersicle) {
		this.codVersicle = codVersicle;
	}

	public BibleEntity getBible() {
		return bible;
	}

	public void setBible(BibleEntity bible) {
		this.bible = bible;
		
		if (bible != null)
			this.codBible = bible.getCodBible();
	}

	public ChapterEntity getChapter() {
		return chapter;
	}

	public void setChapter(ChapterEntity chapter) {
		this.chapter = chapter;
		
		if (chapter != null)
			this.codChapter = chapter.getCodChapter();
	}

	public BookEntity getBook() {
		return book;
	}

	public void setBook(BookEntity book) {
		this.book = book;
		
		if (book != null)
			this.codBook = book.getCodBook();
	}

	public TestamentEntity getTestament() {
		return testament;
	}

	public void setTestament(TestamentEntity testament) {
		this.testament = testament;
		
		if (testament != null)
			this.codTestament = testament.getCodTestament();
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}
}
