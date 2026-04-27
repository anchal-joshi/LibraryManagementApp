package com.myLibrary.LibraryManagementApp.service;

import com.myLibrary.LibraryManagementApp.dto.BorrowRecordRequestDTO;
import com.myLibrary.LibraryManagementApp.dto.BorrowRecordRespondDTO;
import com.myLibrary.LibraryManagementApp.entity.Book;
import com.myLibrary.LibraryManagementApp.entity.BorrowRecord;
import com.myLibrary.LibraryManagementApp.entity.Member;
import com.myLibrary.LibraryManagementApp.repository.BookRepository;
import com.myLibrary.LibraryManagementApp.repository.BorrowRecordRepository;
import com.myLibrary.LibraryManagementApp.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowRecordServices {

    public final BorrowRecordRepository borrowRecordRepository;
    public final MemberRepository memberRepository;
    public final BookRepository bookRepository;

    public BorrowRecordServices(BorrowRecordRepository borrowRecordRepository, MemberRepository memberRepository, BookRepository bookRepository) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
    }

    private BorrowRecordRespondDTO toRespondDTO(BorrowRecord record){
       BorrowRecordRespondDTO dto = new BorrowRecordRespondDTO();
        dto.setBorrowDate(record.getBorrowDate());
        dto.setReturnDate(record.getReturnDate());
        dto.setStatus(record.getStatus());
        dto.setBookId(record.getBook().getId());
        dto.setMemberId(record.getMember().getId());
        return dto;
    }

    @Transactional
    public BorrowRecordRespondDTO borrowBook(BorrowRecordRequestDTO dto){
        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));
        Member member = memberRepository.findById(dto.getMemberId())
                .orElseThrow(() -> new RuntimeException("Member not found"));


        if(!memberRepository.existsById(member.getId()) && !memberRepository.existsById(book.getId())){
            throw new RuntimeException("Wrong Member ID or Wrong Book Id");
        }

      if(book.getQuantity()<=0){
          throw new RuntimeException("Book is not available");
      }

      book.setQuantity(book.getQuantity()-1);
      bookRepository.save(book);

      BorrowRecord record = new BorrowRecord();
      record.setBook(book);
      record.setBorrowDate(LocalDate.now());
      record.setMember(member);
      record.setReturnDate(dto.getReturnDate());
      record.setStatus("BORROWED");

      BorrowRecord saved = borrowRecordRepository.save(record);

      return toRespondDTO(saved);
    }


    @Transactional
    public BorrowRecordRespondDTO returnBook(Long borrowRecordId){
        BorrowRecord record = borrowRecordRepository.findById(borrowRecordId)
                .orElseThrow(()-> new RuntimeException("No Borrow Record with this ID"));

        if(record.getStatus().equals("RETURNED")){
            throw new RuntimeException("Book is already Returned");
        }

        record.setReturnDate(LocalDate.now());
        record.setStatus("RETURNED");

        Book book = record.getBook();
        book.setQuantity(book.getQuantity()+1);
        bookRepository.save(book);

        BorrowRecord saved = borrowRecordRepository.save(record);

        return toRespondDTO(saved);
    }

    @Transactional
    public List<BorrowRecordRespondDTO> memberHistory(Long memberId){
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        return borrowRecordRepository.findByMember(member)
                .stream()
                .map(this:: toRespondDTO)
                .collect(Collectors.toList());
    }
}
