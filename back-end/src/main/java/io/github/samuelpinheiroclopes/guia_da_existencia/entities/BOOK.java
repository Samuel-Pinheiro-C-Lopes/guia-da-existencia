package io.github.samuelpinheiroclopes.guia_da_existencia.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.io.Serializable;
import java.util.List;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Book;

@Entity
@IdClass(BOOK.BOOK_ID.class)
public class BOOK {
	public record BOOK_ID(String COD_BOOK, String BIBLE) implements Serializable {}
	
	@Id
	@Column(nullable = false, columnDefinition = "VARCHAR(100)")
	private String COD_BOOK;
	@Id
	@ManyToOne
	@JoinColumn(name = "COD_BIBLE")
	private BIBLE BIBLE;
	@ManyToOne
	@JoinColumns({
		@JoinColumn(name = "COD_TESTAMENT", referencedColumnName = "COD_TESTAMENT"),
		@JoinColumn(name = "COD_BIBLE", referencedColumnName = "COD_BIBLE", updatable = false, insertable = false)
	})
	private TESTAMENT TESTAMENT;
	@OneToMany(mappedBy = "BOOK")
	private List<CHAPTER> CHAPTERS;
	@Column(nullable = false, columnDefinition = "VARCHAR(100)")
	private String TITLE;
	
	public BOOK() {}
	
	public BOOK(final String codBook, final String codBible) {
		this.COD_BOOK = codBook;
		this.BIBLE = new BIBLE(codBible);
	}
	
	public BOOK(final Book book) {
		this.TITLE = book.title();
		this.COD_BOOK = book.codBook();
		this.BIBLE = new BIBLE(book.codBible());
	}

	public String getCOD_BOOK() {
		return COD_BOOK;
	}

	public void setCOD_BOOK(String cOD_BOOK) {
		COD_BOOK = cOD_BOOK;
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

	public List<CHAPTER> getCHAPTERS() {
		return CHAPTERS;
	}

	public void setCHAPTERS(List<CHAPTER> cHAPTERS) {
		CHAPTERS = cHAPTERS;
	}

	public String getNAME() {
		return TITLE;
	}

	public void setNAME(String nAME) {
		TITLE = nAME;
	}
}
