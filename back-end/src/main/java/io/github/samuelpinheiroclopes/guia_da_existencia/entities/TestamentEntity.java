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
import jakarta.persistence.Table;

@Entity
@Table(name = "TESTAMENT")
@IdClass(TestamentEntity.TestamentId.class)
public class TestamentEntity {
	public record TestamentId(String codTestament, String codBible) implements Serializable {};
	
	@Id
	@Column(columnDefinition = "VARCHAR(20)", name = "COD_TESTAMENT", nullable = false)
	private String codTestament;
	@Id
	@Column(name = "COD_BIBLE", nullable = false)
	private String codBible;
	
	@ManyToOne
	@JoinColumn(name = "COD_BIBLE", insertable = false, updatable = false)
	private BibleEntity bible;
	@OneToMany(mappedBy = "testament")
	private List<BookEntity> books;
	
	public TestamentEntity() { }
	
	public TestamentEntity(final Testament testament) {
		this.codTestament = testament.codTestament();
		this.bible = new BibleEntity(testament.codBible());
	}

	public TestamentEntity(final String codTestament, final String codBible) {
		this.codTestament = codTestament;
		this.bible = new BibleEntity(codBible);
	}

	public String getCodTestament() {
		return codTestament;
	}

	public void setCodTestament(String codTestament) {
		this.codTestament = codTestament;
	}

	public BibleEntity getBible() {
		return bible;
	}

	public void setBible(BibleEntity bible) {
		this.bible = bible;
		
		if (bible != null)
			this.codBible = bible.getCodBible();
	}

	public List<BookEntity> getBooks() {
		return books;
	}

	public void setBooks(List<BookEntity> books) {
		this.books = books;
	}
}
