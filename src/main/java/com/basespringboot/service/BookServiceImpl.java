package com.basespringboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.basespringboot.dto.BookDto;
import com.basespringboot.entity.Book;
import com.basespringboot.repository.BookRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@Service 
@Transactional
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public Book save(BookDto bookDto) {

        Book book = new Book();

        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setIsbn(bookDto.getIsbn());
        book.setPublicationYear(bookDto.getPublicationYear());

        return bookRepository.save(book);
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }
}
