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

@Entity
@IdClass(VERSICLE.VERSICLE_ID.class)
public class VERSICLE {
	public record VERSICLE_ID(String COD_VERSICLE, String BIBLE) implements Serializable {}
	
	@Id
	@Column(columnDefinition = "VARCHAR(20)", unique = false)
	private String COD_VERSICLE;
	@Id
	@ManyToOne
	@JoinColumn(name = "COD_BIBLE")
	private BIBLE BIBLE;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_CHAPTER", referencedColumnName = "COD_CHAPTER"),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private CHAPTER CHAPTER;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_BOOK", referencedColumnName = "COD_BOOK"),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private BOOK BOOK;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name="COD_TESTAMENT", referencedColumnName = "COD_TESTAMENT"),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", insertable = false, updatable = false)
	})
	private TESTAMENT TESTAMENT;
	@Column(nullable = false, columnDefinition = "TEXT")
	private String TEXT;
	
	public VERSICLE() { }
	
	public VERSICLE(final Versicle versicle) {
		this.COD_VERSICLE = versicle.codVersicle();
		this.BIBLE = new BIBLE(versicle.codBible());
		this.CHAPTER = new CHAPTER(versicle.codChapter(), versicle.codBible());
		this.TESTAMENT = new TESTAMENT(versicle.codTestament(), versicle.codBible());
		this.BOOK = new BOOK(versicle.codBook(), versicle.codBible());
		this.TEXT = versicle.text();
	}

	public String getCOD_VERSICLE() {
		return COD_VERSICLE;
	}

	public void setCOD_VERSICLE(String cOD_VERSICLE) {
		COD_VERSICLE = cOD_VERSICLE;
	}

	public CHAPTER getCHAPTER() {
		return CHAPTER;
	}

	public void setCHAPTER(CHAPTER cHAPTER) {
		CHAPTER = cHAPTER;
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

	public String getTEXT() {
		return TEXT;
	}

	public void setTEXT(String tEXT) {
		TEXT = tEXT;
	}
}
