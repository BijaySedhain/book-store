package com.store.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@Table(name = "Author")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID authorId;
    private String firstName;
    private String lastName;
    private String biography;
    @OneToMany(mappedBy = "author")
    private List<Author> authors;
}
