package com.myLibrary.LibraryManagementApp.repository;

import com.myLibrary.LibraryManagementApp.entity.BorrowRecord;
import com.myLibrary.LibraryManagementApp.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByMember(Member member);

}
