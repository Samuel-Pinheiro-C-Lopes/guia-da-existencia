package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BIBLE;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.CHAPTER;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.VERSICLE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VersicleRepository extends JpaRepository<VERSICLE, VERSICLE.VERSICLE_ID> {

    // 1. Fetch all verses inside a specific chapter
    List<VERSICLE> findByCHAPTER(CHAPTER chapter);

    // 2. Full-text search! Find any verse containing a specific keyword within a specific Bible
    @Query("SELECT v FROM VERSICLE v WHERE LOWER(v.TEXT) LIKE LOWER(CONCAT('%', :keyword, '%')) AND v.BIBLE = :bible")
    List<VERSICLE> searchByKeywordInBible(@Param("keyword") String keyword, @Param("bible") BIBLE bible);
}