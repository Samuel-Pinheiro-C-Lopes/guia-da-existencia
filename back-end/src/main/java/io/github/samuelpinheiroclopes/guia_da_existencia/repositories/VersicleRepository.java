package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BibleEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.ChapterEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.VersicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VersicleRepository extends JpaRepository<VersicleEntity, VersicleEntity.VersicleId> {

    // 1. Fetch all verses inside a specific chapter
    List<VersicleEntity> findByChapter(ChapterEntity chapter);

    // 2. Full-text search! Find any verse containing a specific keyword within a specific Bible
    @Query("SELECT v FROM VersicleEntity v WHERE LOWER(v.text) LIKE LOWER(CONCAT('%', :keyword, '%')) AND v.bible = :bible")
    List<VersicleEntity> searchByKeywordInBible(@Param("keyword") String keyword, @Param("bible") BibleEntity bible);
}