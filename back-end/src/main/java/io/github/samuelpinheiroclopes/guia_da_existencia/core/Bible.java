package io.github.samuelpinheiroclopes.guia_da_existencia.core;

import java.util.List;

public record Bible(
	String codBible,
	List<Testament> testaments,
	List<Book> books,
	List<Chapter> chapters,
	List<Versicle> versicle
) {}