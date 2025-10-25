package com.example.BookManagment.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BooksDTOAuthor {
    private String title;
    private String author;
    private Long stock;

}
