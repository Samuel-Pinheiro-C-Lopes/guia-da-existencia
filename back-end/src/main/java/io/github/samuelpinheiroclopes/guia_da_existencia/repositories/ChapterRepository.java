package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BibleEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BookEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.ChapterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChapterRepository extends JpaRepository<ChapterEntity, ChapterEntity.ChapterId> {

    // 1. Fetch all chapters for a specific Book
    List<ChapterEntity> findByBook(BookEntity book);

    // 2. Fetch a specific chapter and eagerly load all of its verses (perfect for an API endpoint that returns a whole chapter to read)
    @Query("SELECT c FROM ChapterEntity c JOIN FETCH c.versicles WHERE c.codChapter = :codChapter AND c.bible = :bible")
    Optional<ChapterEntity> findByIdWithVersicles(@Param("codChapter") String codChapter, @Param("bible") BibleEntity bible);
}