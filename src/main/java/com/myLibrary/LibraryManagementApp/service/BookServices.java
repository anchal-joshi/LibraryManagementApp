package com.myLibrary.LibraryManagementApp.service;

import com.myLibrary.LibraryManagementApp.dto.BookRequestDTO;
import com.myLibrary.LibraryManagementApp.dto.BookRespondDTO;
import com.myLibrary.LibraryManagementApp.entity.Book;
import com.myLibrary.LibraryManagementApp.exception.BookNotFoundException;
import com.myLibrary.LibraryManagementApp.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServices {
    private BookRepository bookRepository;

    public BookServices(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookRespondDTO toRespondDTO(Book book){
        return new BookRespondDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getIsbn(),
                book.getQuantity()
        );

    }

    //Get ALl Books
    public List<BookRespondDTO>getAllBooks(){
        return bookRepository.findAll()
                .stream()
                .map(this::toRespondDTO)
                .collect(Collectors.toList());
    }


    //Get Book by ID
    public BookRespondDTO getBookById(Long id){
        Book book =  bookRepository.findById(id)
                .orElseThrow(()-> new BookNotFoundException(id));

        return toRespondDTO(book);
    }

    //Create a book
    @Transactional
    public BookRespondDTO createBook(BookRequestDTO dto){
        if(bookRepository.findByIsbn(dto.getIsbn()).isPresent()){
            throw new RuntimeException("Isbn already exists");
        }

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setQuantity(dto.getQuantity());
        book.setGenre(dto.getGenre());

        Book saved = bookRepository.save(book);
        return toRespondDTO(saved);
    }

    //Update an existing book
    @Transactional
    public BookRespondDTO updateBook(Long id, BookRequestDTO dto){
        Book existing = bookRepository.findById(id)
                .orElseThrow(()-> new BookNotFoundException(id));

        existing.setTitle(dto.getTitle());
        existing.setAuthor(dto.getAuthor());
        existing.setGenre(dto.getGenre());
        existing.setIsbn(dto.getIsbn());
        existing.setQuantity(dto.getQuantity());

        Book book = bookRepository.save(existing);
        return toRespondDTO(book);
    }

    @Transactional
    public void deleteBook(Long id){
        if(bookRepository.existsById(id)){
            bookRepository.deleteById(id);
        }
        else{
            throw new BookNotFoundException(id);
        }
    }


}
