package io.github.samuelpinheiroclopes.guia_da_existencia.core;

import java.util.List;

public record Chapter (
	String codChapter,
	String codBook,
	String codTestament,
	String codBible,
	List<Versicle> versicles
) {} 