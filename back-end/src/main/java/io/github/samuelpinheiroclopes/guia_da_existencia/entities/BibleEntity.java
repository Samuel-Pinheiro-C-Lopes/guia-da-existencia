package io.github.samuelpinheiroclopes.guia_da_existencia.entities;

import java.util.List;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "BIBLE")
public class BibleEntity {
	@Id
	@Column(columnDefinition = "VARCHAR(20)", name = "COD_BIBLE", nullable = false)
	private String codBible;
	@OneToMany(mappedBy = "bible")
	private List<TestamentEntity> testaments;
	
	public BibleEntity() {}
	
	public BibleEntity(final Bible bible) {
		this.codBible = bible.codBible();
	}
	
	public BibleEntity(final String codBible) {
		this.codBible = codBible;
	}

	public String getCodBible() {
		return codBible;
	}

	public void setCodBible(String codBible) {
		this.codBible = codBible;
	}

	public List<TestamentEntity> getTestaments() {
		return testaments;
	}

	public void setTestaments(List<TestamentEntity> testaments) {
		this.testaments = testaments;
	}
}
