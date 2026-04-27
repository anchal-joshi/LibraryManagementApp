package com.myLibrary.LibraryManagementApp.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="books")
public class Book {
    public Book() {
    }

    public Book(Long id, String title, String author, Long isbn, String genre, int quantity, List<BorrowRecord> borrowRecord) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
        this.quantity = quantity;
        this.borrowRecord = borrowRecord;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false, unique = true)
    private Long isbn;

    @Column(nullable = false)
    private String genre;

    @Column(nullable = false)
    private int quantity;

    @OneToMany(
            mappedBy = "book",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<BorrowRecord> borrowRecord;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Long getIsbn() {
        return isbn;
    }

    public void setIsbn(Long isbn) {
        this.isbn = isbn;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public List<BorrowRecord> getBorrowRecord() {
        return borrowRecord;
    }

    public void setBorrowRecord(List<BorrowRecord> borrowRecord) {
        this.borrowRecord = borrowRecord;
    }
}
