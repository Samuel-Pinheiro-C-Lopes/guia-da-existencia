package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BIBLE;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BOOK;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.TESTAMENT;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BOOK, BOOK.BOOK_ID> {

    // 1. Fetch all books belonging to a specific Testament
    List<BOOK> findByTESTAMENT(TESTAMENT testament);

    // 2. Search for a book by its exact name within a specific Bible (e.g., finding "Gênesis" in the N4 Bible)
    @Query("SELECT b FROM BOOK b WHERE LOWER(b.NAME) = LOWER(:name) AND b.BIBLE = :bible")
    BOOK findByNameAndBible(@Param("name") String name, @Param("bible") BIBLE bible);
    
    // 3. Search for books where the name CONTAINS the search term (case-insensitive)
    @Query("SELECT b FROM BOOK b WHERE LOWER(b.NAME) LIKE LOWER(CONCAT('%', :name, '%')) AND b.BIBLE = :bible")
    List<BOOK> searchByNameInBible(@Param("name") String name, @Param("bible") BIBLE bible);
}