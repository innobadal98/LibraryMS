package com.example.BookManagment.DAO;

import java.util.Optional;

import com.example.BookManagment.Models.Books;
import org.springframework.data.jpa.repository.JpaRepository;



public interface BooksDao extends JpaRepository<Books, Long> {

    Optional<Books> findByBookTitle(String bookTitle);

}
