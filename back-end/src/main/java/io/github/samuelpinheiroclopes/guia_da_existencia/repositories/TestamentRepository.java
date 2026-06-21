package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BibleEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.TestamentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestamentRepository extends JpaRepository<TestamentEntity, TestamentEntity.TestamentId> {

    // 1. Fetch all testaments for a specific Bible
    List<TestamentEntity> findByBible(BibleEntity bible);

    // 2. Fetch a Testament and eagerly load all of its Books in a single query (prevents N+1 problem)
    @Query("SELECT t FROM TestamentEntity t JOIN FETCH t.books WHERE t.codTestament = :codTestament AND t.bible = :bible")
    TestamentEntity findByIdWithBooks(@Param("codTestament") String codTestament, @Param("bible") BibleEntity bible);
}