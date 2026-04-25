package com.myLibrary.LibraryManagementApp.dto;

import com.myLibrary.LibraryManagementApp.entity.Book;
import com.myLibrary.LibraryManagementApp.entity.Member;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class BorrowRecordRequestDTO {

    public BorrowRecordRequestDTO(LocalDate borrowDate, LocalDate returnDate, String status, Long bookId, Long memberId) {
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status = status;
        this.bookId = bookId;
        this.memberId = memberId;
    }

    public BorrowRecordRequestDTO() {
    }

    @NotNull(message = "Borrow Date is required")
    private LocalDate borrowDate;

        @NotNull(message = "Return Date is required")
        private LocalDate returnDate;

        @NotBlank(message = "Status is required")
        private String status;

        private Long bookId;

        private Long memberId;


    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
}
