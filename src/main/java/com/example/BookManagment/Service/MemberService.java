package com.example.BookManagment.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.example.BookManagment.DAO.BooksDao;
import com.example.BookManagment.DAO.MembersDao;
import com.example.BookManagment.DTO.MemberDTO;
import com.example.BookManagment.DTO.MemberOnlyDTO;
import com.example.BookManagment.Models.Members;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class MemberService {
    @Autowired
    private MembersDao membersDao;

    @Autowired
    private BooksDao books_dao;

    public Members addmembers(MemberDTO memberDTO) {
        Members member = new Members();
        member.setMembername(memberDTO.getMemberName());
        return membersDao.save(member);
    }

    public List<MemberOnlyDTO> getAll() {
        return membersDao.findAll() // get all Member entities
                .stream()
                .map(member -> new MemberOnlyDTO(member.getMembername())) // convert to DTO
                .collect(Collectors.toList());

    }
}
