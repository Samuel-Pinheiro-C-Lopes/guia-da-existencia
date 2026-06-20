package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BIBLE;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BOOK;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.CHAPTER;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChapterRepository extends JpaRepository<CHAPTER, CHAPTER.CHAPTER_ID> {

    // 1. Fetch all chapters for a specific Book
    List<CHAPTER> findByBOOK(BOOK book);

    // 2. Fetch a specific chapter and eagerly load all of its verses (perfect for an API endpoint that returns a whole chapter to read)
    @Query("SELECT c FROM CHAPTER c JOIN FETCH c.VERSICLES WHERE c.COD_CHAPTER = :codChapter AND c.BIBLE = :bible")
    Optional<CHAPTER> findByIdWithVersicles(@Param("codChapter") String codChapter, @Param("bible") BIBLE bible);
}