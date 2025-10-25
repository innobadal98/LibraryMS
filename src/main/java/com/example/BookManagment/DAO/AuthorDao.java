package com.example.BookManagment.DAO;


import java.util.Optional;

import com.example.BookManagment.Models.Author;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AuthorDao extends JpaRepository<Author, Long> {

    Optional<Author> findByAuthorname(String authorname);

}
