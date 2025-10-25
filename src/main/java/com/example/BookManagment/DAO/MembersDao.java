package com.example.BookManagment.DAO;


import java.util.Optional;

import com.example.BookManagment.Models.Members;
import org.springframework.data.jpa.repository.JpaRepository;



public interface MembersDao extends JpaRepository<Members, Long> {
    Optional<Members> findByMembername(String name);
}

