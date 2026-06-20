package io.github.samuelpinheiroclopes.guia_da_existencia.entities;

import java.io.Serializable;
import java.util.List;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Testament;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
@IdClass(TESTAMENT.TESTAMENT_ID.class)
public class TESTAMENT {
	public record TESTAMENT_ID(String COD_TESTAMENT, String BIBLE) implements Serializable {};
	
	@Id
	@Column(columnDefinition = "VARCHAR(20)", nullable = false)
	private String COD_TESTAMENT;
	@Id
	@ManyToOne
	@JoinColumn(name = "COD_BIBLE")
	private BIBLE BIBLE;
	@OneToMany(mappedBy = "TESTAMENT")
	private List<BOOK> BOOKS;
	
	public TESTAMENT() { }
	
	public TESTAMENT(final Testament testament) {
		this.COD_TESTAMENT = testament.codTestament();
		this.BIBLE = new BIBLE(testament.codBible());
	}

	public TESTAMENT(final String codTestament, final String codBible) {
		this.COD_TESTAMENT = codTestament;
		this.BIBLE = new BIBLE(codBible);
	}
	
	public BIBLE getBIBLE() {
		return BIBLE;
	}

	public void setBIBLE(BIBLE bIBLE) {
		BIBLE = bIBLE;
	}

	public List<BOOK> getBOOKS() {
		return BOOKS;
	}

	public void setBOOKS(List<BOOK> bOOKS) {
		BOOKS = bOOKS;
	}
}
