package io.github.samuelpinheiroclopes.guia_da_existencia.repositories;

import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BibleEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.BookEntity;
import io.github.samuelpinheiroclopes.guia_da_existencia.entities.TestamentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, BookEntity.BookId> {

    // 1. Fetch all books belonging to a specific Testament
    List<BookEntity> findByTestament(TestamentEntity testament);

    // 2. Search for a book by its exact name within a specific Bible (e.g., finding "Gênesis" in the N4 Bible)
    @Query("SELECT b FROM BookEntity b WHERE LOWER(b.title) = LOWER(:title) AND b.bible = :bible")
    BookEntity findByNameAndBible(@Param("title") String title, @Param("bible") BibleEntity bible);
    
    // 3. Search for books where the name CONTAINS the search term (case-insensitive)
    @Query("SELECT b FROM BookEntity b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%')) AND b.bible = :bible")
    List<BookEntity> searchByNameInBible(@Param("title") String title, @Param("bible") BibleEntity bible);
}