package com.store.service;

import com.store.entity.Book;
import com.store.exception.BookNotFoundException;
import com.store.repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        if (books.isEmpty()) {
            log.warn("No books found in the repository at {}", System.currentTimeMillis());
            throw new BookNotFoundException("No books found");
        }
        return books;
    }

    public Book getBookById(UUID id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with ID {} not found at {}", id, System.currentTimeMillis());
                    return new BookNotFoundException("Book not found with ID: " + id);
                });
    }
}
