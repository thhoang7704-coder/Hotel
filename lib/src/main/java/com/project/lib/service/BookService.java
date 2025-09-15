package com.project.lib.service;

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;

import com.project.lib.dto.BookDTO;
import com.project.lib.model.Book;

public interface BookService {

    List<Book> getAllBooks();

    void createBook(BookDTO bookDTO);

    Optional<Book> getById(Long id);

    Book updateBook(Long id, BookDTO bookDTO) throws Exception;
}
