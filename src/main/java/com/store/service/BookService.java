package com.store.service;

import com.store.entity.Book;
import com.store.exception.BookNotFoundException;
import com.store.repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
