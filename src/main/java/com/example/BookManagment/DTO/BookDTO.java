package com.example.BookManagment.DTO;


import com.example.BookManagment.Models.Books;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {
    private String title;
    private String author;
    private Long stock;

    public BookDTO(Books book) {
        this.title = book.getBookTitle();
        this.author = book.getAuthor() != null ? book.getAuthor().getAuthorname() : null;
        this.stock = book.getStock();
    }
}