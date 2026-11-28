package com.merida.tecnm.mx.library.persistence;

import com.merida.tecnm.mx.library.domain.Book;
import com.merida.tecnm.mx.library.domain.repository.BookRepository;
import com.merida.tecnm.mx.library.persistence.crud.LibroCrudRepository;
import com.merida.tecnm.mx.library.persistence.mapper.BookMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
public class LibroRepositoryImpl implements BookRepository {
    private final LibroCrudRepository libroCrudRepository;
    private final BookMapper bookMapper;

    public LibroRepositoryImpl(LibroCrudRepository libroCrudRepository, BookMapper bookMapper) {
        this.libroCrudRepository = libroCrudRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    public List<Book> findAll() {
        return StreamSupport.stream(libroCrudRepository.findAll().spliterator(), false)
                .map(bookMapper::toBook)
                .toList();
    }

    @Override
    public Optional<Book> findById(Integer idLibro) {
        return libroCrudRepository.findById(idLibro).map(bookMapper::toBook);
    }

    @Override
    public List<Book> findByCategoryIdAndActive(Integer idCategoria) {
        return libroCrudRepository.findByIdCategoriaAndActivoTrue(idCategoria).stream()
                .map(bookMapper::toBook)
                .toList();
    }

    @Override
    public Book save(Book book) {
        return bookMapper.toBook(libroCrudRepository.save(bookMapper.toLibro(book)));
    }

    @Override
    public boolean deleteById(Integer idLibro) {
        if (!libroCrudRepository.existsById(idLibro)) {
            return false;
        }
        libroCrudRepository.deleteById(idLibro);
        return true;
    }
}
