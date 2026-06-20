package io.github.samuelpinheiroclopes.guia_da_existencia.core;

import java.util.List;

public record Book (
		String codBook,
		String codTestament,
		String codBible,
		String title,
		List<Chapter> chapters
) {} 