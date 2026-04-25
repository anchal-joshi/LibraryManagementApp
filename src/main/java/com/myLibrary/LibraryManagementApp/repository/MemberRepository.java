package com.myLibrary.LibraryManagementApp.repository;

import com.myLibrary.LibraryManagementApp.entity.BorrowRecord;
import com.myLibrary.LibraryManagementApp.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {


    boolean existsByEmail(String email);
}
