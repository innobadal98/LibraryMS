package com.example.BookManagment.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.example.BookManagment.DAO.AuthorDao;
import com.example.BookManagment.DAO.BooksDao;
import com.example.BookManagment.DTO.BookDTO;
import com.example.BookManagment.DTO.BookDTOMember;
import com.example.BookManagment.DTO.BooksDTOAuthor;
import com.example.BookManagment.Models.Author;
import com.example.BookManagment.Models.Books;
import com.example.BookManagment.Models.Members;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BooksDao bookrepo;
    private final AuthorDao authorDao;

    public BooksDTOAuthor addBook(BooksDTOAuthor dto) {
        Author author = authorDao.findByAuthorname(dto.getAuthor())
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Books book = new Books();
        book.setBookTitle(dto.getTitle());
        book.setStock(dto.getStock());
        book.setAuthor(author);
        Books savedBook = bookrepo.save(book);

        return new BooksDTOAuthor(
                savedBook.getBookTitle(),
                savedBook.getAuthor().getAuthorname(),
                savedBook.getStock());
    }

    public List<BookDTO> getAllBooks() {
        return bookrepo.findAll().stream()
                .map(BookDTO::new)
                .collect(Collectors.toList());
    }

    public List<BookDTOMember> getAllBooksWithMembers() {
        List<Books> books = bookrepo.findAll();

        return books.stream().map(book -> {
            BookDTOMember dto = new BookDTOMember();
            dto.setTitle(book.getBookTitle());

            if (book.getMembers() != null && !book.getMembers().isEmpty()) {
                Set<String> memberNames = book.getMembers().stream()
                        .map(Members::getMembername) // get member name
                        .collect(Collectors.toSet());
                dto.setMemberNames(memberNames);
            }

            return dto;
        }).toList();
    }

}