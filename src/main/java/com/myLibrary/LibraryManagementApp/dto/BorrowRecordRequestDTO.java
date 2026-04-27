package com.myLibrary.LibraryManagementApp.dto;

import com.myLibrary.LibraryManagementApp.entity.Book;
import com.myLibrary.LibraryManagementApp.entity.Member;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class BorrowRecordRequestDTO {

    public BorrowRecordRequestDTO(LocalDate returnDate, Long bookId, Long memberId) {
        this.returnDate = returnDate;
        this.bookId = bookId;
        this.memberId = memberId;
    }

    public BorrowRecordRequestDTO() {
    }



        @NotNull(message = "Return Date is required")
        private LocalDate returnDate;



        private Long bookId;

        private Long memberId;



    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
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
