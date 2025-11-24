package de.oberamsystems.slm_ai.repository;

import de.oberamsystems.slm_ai.model.ReadingSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReadingSessionRepository extends JpaRepository<ReadingSession, Long> {
}
