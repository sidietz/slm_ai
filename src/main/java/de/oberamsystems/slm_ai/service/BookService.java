package de.oberamsystems.slm_ai.service;

import de.oberamsystems.slm_ai.model.Book;
import de.oberamsystems.slm_ai.model.ReadingSession;
import de.oberamsystems.slm_ai.repository.BookRepository;
import de.oberamsystems.slm_ai.repository.ReadingSessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final ReadingSessionRepository readingSessionRepository;

    public BookService(BookRepository bookRepository, ReadingSessionRepository readingSessionRepository) {
        this.bookRepository = bookRepository;
        this.readingSessionRepository = readingSessionRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public List<ReadingSession> getAllReadingSessions() {
        return readingSessionRepository.findAll();
    }

    public ReadingSession saveReadingSession(Long bookId, LocalDateTime startTime, LocalDateTime endTime) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + bookId));
        ReadingSession session = new ReadingSession(book, startTime, endTime);
        return readingSessionRepository.save(session);
    }
}
