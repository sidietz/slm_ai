package de.oberamsystems.slm_ai.controller;

import de.oberamsystems.slm_ai.model.Book;
import de.oberamsystems.slm_ai.model.ReadingSession;
import de.oberamsystems.slm_ai.service.BookService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books")
    public String getBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    @PostMapping("/books")
    public String addBook(@RequestParam String title, @RequestParam String author) {
        bookService.saveBook(new Book(title, author));
        return "redirect:/books";
    }

    @GetMapping("/sessions")
    public String getSessions(Model model) {
        model.addAttribute("sessions", bookService.getAllReadingSessions());
        model.addAttribute("books", bookService.getAllBooks());
        return "sessions";
    }

    @PostMapping("/sessions")
    public String addSession(@RequestParam Long bookId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        bookService.saveReadingSession(bookId, startTime, endTime);
        return "redirect:/sessions";
    }
}
