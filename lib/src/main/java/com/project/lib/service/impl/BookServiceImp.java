package com.project.lib.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.lib.dto.BookDTO;
import com.project.lib.model.Book;
import com.project.lib.repository.BookRepository;
import com.project.lib.service.BookService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BookServiceImp implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        List<Book> listBook = bookRepository.findAll();
        return listBook;

    }

    @Override
    public void createBook(BookDTO bookDTO) {
        // để tạo 1 đối tượng cần 1 đối tượng để hứng nó
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setQuantity(bookDTO.getQuantity());
        book.setStatus(bookDTO.getStatus());
        book.setType(bookDTO.getType());
        bookRepository.save(book);

    }

    @Override
    public Optional<Book> getById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book updateBook(Long id, BookDTO bookDTO) throws Exception {
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("ko tim thay id = " + id));
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setQuantity(bookDTO.getQuantity());
        book.setStatus(bookDTO.getStatus());
        book.setType(bookDTO.getType());
        bookRepository.save(book);
        return book;
    }

}
