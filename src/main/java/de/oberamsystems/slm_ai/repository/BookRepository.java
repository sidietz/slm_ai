package de.oberamsystems.slm_ai.repository;

import de.oberamsystems.slm_ai.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
