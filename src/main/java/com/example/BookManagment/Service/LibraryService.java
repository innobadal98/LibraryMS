package com.example.BookManagment.Service;

import com.example.BookManagment.DAO.BooksDao;
import com.example.BookManagment.DAO.MembersDao;
import com.example.BookManagment.DTO.BookDTOresponse;
import com.example.BookManagment.Models.Books;
import com.example.BookManagment.Models.Members;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibraryService {

    private final MembersDao memberRepo;
    private final BooksDao bookRepo;

    @Transactional
    public void borrowBookByNames(String memberName, String bookTitle) {
        Members member = memberRepo.findByMembername(memberName)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        Books book = bookRepo.findByBookTitle(bookTitle)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getStock() < 1) {
            throw new RuntimeException("Book out of stock!");
        }

        book.setStock(book.getStock() - 1);

        member.getBooks().add(book);
        book.getMembers().add(member);

        memberRepo.save(member);
        bookRepo.save(book);
    }

    public BookDTOresponse getbookstock(String title) {
        Books book = bookRepo.findByBookTitle(title).orElseThrow(() -> new RuntimeException("Book Not found"));
        return new BookDTOresponse(book.getBookTitle(), book.getStock());
    }
}
