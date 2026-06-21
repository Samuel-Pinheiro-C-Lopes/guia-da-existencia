package io.github.samuelpinheiroclopes.guia_da_existencia.entities;

import java.io.Serializable;
import java.util.List;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Chapter;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "CHAPTER")
@IdClass(ChapterEntity.ChapterId.class)
public class ChapterEntity {
	public record ChapterId(String codChapter, String codBible) implements Serializable {}
	
	@Id
	@Column(nullable = false, name = "COD_CHAPTER", columnDefinition = "VARCHAR(20)")
	private String codChapter;
	@Id
	@Column(name = "COD_BIBLE", insertable = false, updatable = false)
	private String codBible;
	@Column(name = "COD_BOOK", nullable = false)
	private String codBook;
	@Column(name = "COD_TESTAMENT", nullable = false)
	private String codTestament;
	
	@ManyToOne
	@JoinColumn(name = "COD_BIBLE", insertable = false, updatable = false)
	private BibleEntity bible;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_BOOK", referencedColumnName = "COD_BOOK", insertable = false, updatable = false),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private BookEntity book;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_TESTAMENT", referencedColumnName = "COD_TESTAMENT", insertable = false, updatable = false),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private TestamentEntity testament;
	@OneToMany(mappedBy = "chapter")
	private List<VersicleEntity> versicles;
	
	public ChapterEntity() {}
	 
	public ChapterEntity(final Chapter chapter) {
		this.codChapter = chapter.codChapter();
		this.bible = new BibleEntity(chapter.codBible());
	}
	
	public ChapterEntity(String codChapter, String codBible) {
		this.codChapter = codChapter;
		this.bible = new BibleEntity(codBible);
	}

	public String getCodChapter() {
		return codChapter;
	}

	public void setCodChapter(String codChapter) {
		this.codChapter = codChapter;
	}

	public BibleEntity getBible() {
		return bible;
	}

	public void setBible(BibleEntity bible) {
		this.bible = bible;
		
		if (bible != null)
			this.codBible = bible.getCodBible();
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

	public List<VersicleEntity> getVersicles() {
		return versicles;
	}

	public void setVersicles(List<VersicleEntity> versicles) {
		this.versicles = versicles;
	}
}
