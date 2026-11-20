package com.basespringboot.service;

import java.util.List;
import com.basespringboot.dto.BookDto;
import com.basespringboot.entity.Book;

public interface BookService {

    Book save(BookDto bookDto);

    List<Book> findAll();

    List<Book> findByAuthor(String author);

}