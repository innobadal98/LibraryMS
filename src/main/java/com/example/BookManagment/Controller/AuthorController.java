package com.example.BookManagment.Controller;

import java.util.List;
import java.util.Set;

import com.example.BookManagment.DTO.AuthorDTO;
import com.example.BookManagment.Service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/author")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping("/add")
    public ResponseEntity<AuthorDTO> addAuthor(@RequestBody AuthorDTO dto) {
        System.out.println("Swagger raw DTO => " + dto);
        AuthorDTO savedAuthorDTO = authorService.addAuthor(dto);
        return ResponseEntity.ok(savedAuthorDTO);
    }

    @GetMapping("/getall")
    public ResponseEntity<Set<AuthorDTO>> getAllAuthors() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }
}
