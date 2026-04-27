package com.myLibrary.LibraryManagementApp.controller;

import com.myLibrary.LibraryManagementApp.dto.BorrowRecordRequestDTO;
import com.myLibrary.LibraryManagementApp.dto.BorrowRecordRespondDTO;
import com.myLibrary.LibraryManagementApp.service.BorrowRecordServices;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowRecordServices borrowRecordServices;

    public BorrowController(BorrowRecordServices borrowRecordServices) {
        this.borrowRecordServices = borrowRecordServices;
    }

    @PostMapping
    public ResponseEntity<BorrowRecordRespondDTO>borrow(@Valid @RequestBody BorrowRecordRequestDTO dto){
        BorrowRecordRespondDTO borrowed = borrowRecordServices.borrowBook(dto);
        return ResponseEntity.ok(borrowed);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BorrowRecordRespondDTO>returnBook(
            @PathVariable Long id
           ){
        BorrowRecordRespondDTO returned = borrowRecordServices.returnBook(id);
        return ResponseEntity.ok(returned);
    }

    @GetMapping("/member/{id}")
    public ResponseEntity<List<BorrowRecordRespondDTO>>memberHistory(
            @PathVariable Long id) {
        return ResponseEntity.ok(borrowRecordServices.memberHistory(id));
    }
}
