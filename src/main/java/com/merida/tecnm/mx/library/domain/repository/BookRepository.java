package com.merida.tecnm.mx.library.domain.repository;

import com.merida.tecnm.mx.library.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    List<Book> findAll();

    Optional<Book> findById(Integer idLibro);

    List<Book> findByCategoryIdAndActive(Integer idCategoria);

    Book save(Book book);

    boolean deleteById(Integer idLibro);
}
