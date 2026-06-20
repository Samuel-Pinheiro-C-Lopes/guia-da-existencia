package io.github.samuelpinheiroclopes.guia_da_existencia.entities;

import java.util.List;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class BIBLE {
	@Id
	@Column(columnDefinition = "VARCHAR(20)", unique = true, nullable = false)
	private String COD_BIBLE;
	@OneToMany(mappedBy = "BIBLE")
	private List<TESTAMENT> TESTAMENTS;
	
	public BIBLE() {}
	
	public BIBLE(final Bible bible) {
		this.COD_BIBLE = bible.codBible();
	}
	
	public BIBLE(final String codBible) {
		this.COD_BIBLE = codBible;
	}

	public String getCOD_BIBLE() {
		return COD_BIBLE;
	}

	public void setCOD_BIBLE(String cOD_BIBLE) {
		COD_BIBLE = cOD_BIBLE;
	}

	public List<TESTAMENT> getTESTAMENTS() {
		return TESTAMENTS;
	}

	public void setTESTAMENTS(List<TESTAMENT> tESTAMENTS) {
		TESTAMENTS = tESTAMENTS;
	}
}
