package com.example.BookManagment.Controller;

import java.util.List;

import com.example.BookManagment.DTO.BookDTO;
import com.example.BookManagment.DTO.BooksDTOAuthor;
import com.example.BookManagment.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BooksController {

    private final BookService booksService;

    @PostMapping("/add")
    public ResponseEntity<BooksDTOAuthor> addBook(@RequestBody BooksDTOAuthor dto) {
        return ResponseEntity.ok(booksService.addBook(dto));
    }

    @GetMapping("/with_members")
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(booksService.getAllBooks());
    }
}