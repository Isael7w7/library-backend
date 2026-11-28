package com.merida.tecnm.mx.library.domain.service;

import com.merida.tecnm.mx.library.domain.Book;
import com.merida.tecnm.mx.library.domain.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Optional<Book> findById(Integer idLibro) {
        return bookRepository.findById(idLibro);
    }

    public List<Book> findByCategoryIdAndActive(Integer idCategoria) {
        return bookRepository.findByCategoryIdAndActive(idCategoria);
    }

    public Book save(Book book) {
        return bookRepository.save(book);
    }

    public boolean deleteById(Integer idLibro) {
        return bookRepository.deleteById(idLibro);
    }
}
