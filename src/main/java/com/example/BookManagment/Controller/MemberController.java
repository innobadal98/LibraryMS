package com.example.BookManagment.Controller;

import java.util.List;

import com.example.BookManagment.DTO.MemberDTO;
import com.example.BookManagment.DTO.MemberOnlyDTO;
import com.example.BookManagment.Models.Members;
import com.example.BookManagment.Service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService membersService;

    @PutMapping("/add")
    public ResponseEntity<Members> addMember(MemberDTO memberDTO) {
        return ResponseEntity.ok(membersService.addmembers(memberDTO));
    }

    @GetMapping("/members")
    public ResponseEntity<List<MemberOnlyDTO>> getAllMembers() {
        return ResponseEntity.ok(membersService.getAll());
    }

}
