package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BIBLE;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.TESTAMENT;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestamentRepository extends JpaRepository<TESTAMENT, TESTAMENT.TESTAMENT_ID> {

    // 1. Fetch all testaments for a specific Bible
    List<TESTAMENT> findByBIBLE(BIBLE bible);

    // 2. Fetch a Testament and eagerly load all of its Books in a single query (prevents N+1 problem)
    @Query("SELECT t FROM TESTAMENT t JOIN FETCH t.BOOKS WHERE t.COD_TESTAMENT = :codTestament AND t.BIBLE = :bible")
    TESTAMENT findByIdWithBooks(@Param("codTestament") String codTestament, @Param("bible") BIBLE bible);
}