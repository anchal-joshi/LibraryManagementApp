package com.myLibrary.LibraryManagementApp.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookRequestDTO {
    public BookRequestDTO(String title, String author, Long isbn, int quantity, String genre) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.quantity = quantity;
        this.genre = genre;
    }

    public BookRequestDTO() {
    }

    @NotBlank(message = "Title is required")
    private String title;

    private String author;

    @NotNull(message = "isbn is required")
    private Long isbn;

    @NotNull(message = "quantity is required")
    private int quantity;

    @NotBlank(message = "genre is required")
    private String genre;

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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
