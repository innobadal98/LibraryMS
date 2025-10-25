package com.example.BookManagment.DTO;

import java.util.Set;

import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberDTO {
    private String memberName;
    private Set<String> books;
}