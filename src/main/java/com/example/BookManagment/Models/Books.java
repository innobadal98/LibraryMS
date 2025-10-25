package com.example.BookManagment.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Books {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;
    private String bookTitle;
    private Long stock;

    @ManyToOne
    @JoinColumn(name="authorId")
    private Author author;

    @ManyToMany(mappedBy = "books")
    @EqualsAndHashCode.Exclude
    private Set<Members> members = new HashSet<>();

}
