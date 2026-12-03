package com.basespringboot.service;

import com.basespringboot.dto.BookDto;
import com.basespringboot.entity.Book;
import java.util.List;

public interface BookService {
    Book save(BookDto bookDto);
    List<Book> findAll();
    List<Book> findByAuthor(String author);
    List<Book> findByCategory(String name);
    Book update(Long id, BookDto bookDto);

    void delete(Long id);
}
