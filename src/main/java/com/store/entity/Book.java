package com.store.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
@Table(name = "Book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID bookId;
    private String title;
    private String genre;
    private String description;
    private String isbn;
    private String publisher;
    private int publicationYear;
    private double price;
    private int stockQuantity;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;
}
