package com.basespringboot.service;

import com.basespringboot.dto.BookDto;
import com.basespringboot.entity.Book;
import com.basespringboot.entity.Category;
import com.basespringboot.repository.BookRepository;
import com.basespringboot.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
@Transactional
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public Book save(BookDto bookDto) {
        Category category = categoryRepository.findById(bookDto.getCategoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));

        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setIsbn(bookDto.getIsbn());
        book.setPublicationYear(bookDto.getPublicationYear());
        book.setCategory(category);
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

    @Override
    public List<Book> findByCategory(String name) {
        return bookRepository.findByCategoryName(name);
    }

    @Override
    public Book update(Long id, BookDto bookDto) {

    Book book = bookRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Livre introuvable"
        ));

    book.setTitle(bookDto.getTitle());
    book.setAuthor(bookDto.getAuthor());
    book.setIsbn(bookDto.getIsbn());
    book.setPublicationYear(bookDto.getPublicationYear());

    return bookRepository.save(book);
    }

    @Override
    public void delete(Long id) {

    if (!bookRepository.existsById(id)) {
        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Livre introuvable"
        );
    }

    bookRepository.deleteById(id);
    }
}
