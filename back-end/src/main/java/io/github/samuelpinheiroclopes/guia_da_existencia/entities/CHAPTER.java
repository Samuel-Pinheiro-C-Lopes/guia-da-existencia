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

@Entity
@IdClass(CHAPTER.CHAPTER_ID.class)
public class CHAPTER {
	public record CHAPTER_ID(String COD_CHAPTER, String BIBLE) implements Serializable {}
	
	@Id
	@Column(nullable = false, columnDefinition = "VARCHAR(20)")
	private String COD_CHAPTER;
	@Id
	@ManyToOne
	@JoinColumn(name = "COD_BIBLE")
	private BIBLE BIBLE;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_BOOK", referencedColumnName = "COD_BOOK"),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private BOOK BOOK;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_TESTAMENT", referencedColumnName = "COD_TESTAMENT"),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private TESTAMENT TESTAMENT;
	@OneToMany(mappedBy = "CHAPTER")
	private List<VERSICLE> VERSICLES;
	
	public CHAPTER() {}
	 
	public CHAPTER(final Chapter chapter) {
		this.COD_CHAPTER = chapter.codChapter();
		this.BIBLE = new BIBLE(chapter.codBible());
	}
	
	public CHAPTER(String codChapter, String codBible) {
		this.COD_CHAPTER = codChapter;
		this.BIBLE = new BIBLE(codBible);
	}

	public String getCOD_CHAPTER() {
		return COD_CHAPTER;
	}

	public void setCOD_CHAPTER(String cOD_CHAPTER) {
		COD_CHAPTER = cOD_CHAPTER;
	}

	public BOOK getBOOK() {
		return BOOK;
	}

	public void setBOOK(BOOK bOOK) {
		BOOK = bOOK;
	}

	public TESTAMENT getTESTAMENT() {
		return TESTAMENT;
	}

	public void setTESTAMENT(TESTAMENT tESTAMENT) {
		TESTAMENT = tESTAMENT;
	}

	public BIBLE getBIBLE() {
		return BIBLE;
	}

	public void setBIBLE(BIBLE bIBLE) {
		BIBLE = bIBLE;
	}

	public List<VERSICLE> getVERSICLES() {
		return VERSICLES;
	}

	public void setVERSICLES(List<VERSICLE> vERSICLES) {
		VERSICLES = vERSICLES;
	}
}
