package com.myLibrary.LibraryManagementApp.repository;

import com.myLibrary.LibraryManagementApp.entity.BorrowRecord;
import com.myLibrary.LibraryManagementApp.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByPhone(Long phone);

    boolean existsByEmail(String email);
}
