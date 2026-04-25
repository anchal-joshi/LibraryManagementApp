package com.myLibrary.LibraryManagementApp.repository;

import com.myLibrary.LibraryManagementApp.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByMemberId(Long memberId);

}
