package io.github.samuelpinheiroclopes.guia_da_existencia.core;

import java.util.List;

public record Testament (
	String codTestament,
	String codBible,
	List<Book> books
) {}