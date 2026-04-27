package com.myLibrary.LibraryManagementApp.controller;

import com.myLibrary.LibraryManagementApp.dto.BookRequestDTO;
import com.myLibrary.LibraryManagementApp.dto.BookRespondDTO;
import com.myLibrary.LibraryManagementApp.service.BookServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookServices bookServices;

    public BookController(BookServices bookServices) {
        this.bookServices = bookServices;
    }

    @GetMapping
    public ResponseEntity<List<BookRespondDTO>>getAll(){
        return ResponseEntity.ok(bookServices.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookRespondDTO>getBookById(@PathVariable Long id){
        return ResponseEntity.ok(bookServices.getBookById(id));
    }

    @PostMapping
    public ResponseEntity<BookRespondDTO>create(@Valid @RequestBody BookRequestDTO dto){
        BookRespondDTO created = bookServices.createBook(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookRespondDTO>update(@PathVariable Long id,
                                                @Valid @RequestBody BookRequestDTO dto){
        BookRespondDTO updated = bookServices.updateBook(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>delete(@PathVariable Long id){
        bookServices.deleteBook(id);
        return ResponseEntity.ok("Book deleted");
    }


}
