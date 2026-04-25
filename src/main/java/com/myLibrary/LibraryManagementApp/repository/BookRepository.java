package com.myLibrary.LibraryManagementApp.repository;

import com.myLibrary.LibraryManagementApp.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book>findByAuthor(String author);
}
