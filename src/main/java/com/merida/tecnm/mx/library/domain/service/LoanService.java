package com.merida.tecnm.mx.library.domain.service;

import com.merida.tecnm.mx.library.domain.Book;
import com.merida.tecnm.mx.library.domain.Loan;
import com.merida.tecnm.mx.library.domain.LoanItem;
import com.merida.tecnm.mx.library.domain.repository.BookRepository;
import com.merida.tecnm.mx.library.domain.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;

    public LoanService(LoanRepository loanRepository, BookRepository bookRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional(readOnly = true)
    public List<Loan> getAll() {
        return loanRepository.getAll();
    }

    @Transactional(readOnly = true)
    public Optional<Loan> getById(Integer id) {
        return loanRepository.getById(id);
    }

    @Transactional(readOnly = true)
    public List<Loan> getByUserId(Integer userId) {
        return loanRepository.getByUserId(userId);
    }

    @Transactional
    public Loan save(Loan loan) {
        if (loan.getUserId() == null || !loanRepository.userExists(loan.getUserId())) {
            throw new ResourceNotFoundException("No existe el usuario indicado.");
        }
        if (loan.getItems() == null || loan.getItems().isEmpty()) {
            throw new BusinessValidationException("El préstamo debe incluir al menos un libro.");
        }

        Map<Integer, Integer> quantitiesByBook = new HashMap<>();
        for (LoanItem item : loan.getItems()) {
            if (item.getBookId() == null) {
                throw new BusinessValidationException("Cada detalle debe indicar un libro.");
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new BusinessValidationException("La cantidad de cada libro debe ser mayor que cero.");
            }
            if (quantitiesByBook.putIfAbsent(item.getBookId(), item.getQuantity()) != null) {
                throw new BusinessValidationException("No se permiten libros duplicados en los detalles del préstamo.");
            }
        }

        Map<Integer, Book> books = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : quantitiesByBook.entrySet()) {
            Book book = bookRepository.findById(entry.getKey())
                    .orElseThrow(() -> new ResourceNotFoundException("No existe el libro con ID " + entry.getKey() + "."));
            if (!Boolean.TRUE.equals(book.getActivo())) {
                throw new BusinessValidationException("El libro con ID " + entry.getKey() + " no está activo.");
            }
            if (book.getStock() == null || book.getStock() < entry.getValue()) {
                throw new BusinessValidationException("Stock insuficiente para el libro con ID " + entry.getKey() + ".");
            }
            books.put(entry.getKey(), book);
        }

        for (Map.Entry<Integer, Integer> entry : quantitiesByBook.entrySet()) {
            Book book = books.get(entry.getKey());
            book.setStock(book.getStock() - entry.getValue());
            bookRepository.save(book);
        }

        if (loan.getLoanDate() == null) {
            loan.setLoanDate(LocalDateTime.now());
        }
        if (loan.getEstimatedReturnDate() == null) {
            loan.setEstimatedReturnDate(loan.getLoanDate().plusDays(7));
        }
        if (loan.getStatus() == null || loan.getStatus().isBlank()) {
            loan.setStatus("ACTIVO");
        }
        loan.setLoanId(null);
        return loanRepository.save(loan);
    }

    @Transactional
    public Loan returnLoan(Integer id) {
        Loan loan = loanRepository.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el préstamo con ID " + id + "."));
        if ("DEVUELTO".equalsIgnoreCase(loan.getStatus())) {
            throw new BusinessValidationException("El préstamo ya fue devuelto.");
        }

        for (LoanItem item : loan.getItems()) {
            Book book = bookRepository.findById(item.getBookId())
                    .orElseThrow(() -> new ResourceNotFoundException("No existe el libro con ID " + item.getBookId() + "."));
            book.setStock((book.getStock() == null ? 0 : book.getStock()) + item.getQuantity());
            bookRepository.save(book);
        }

        loan.setStatus("DEVUELTO");
        return loanRepository.save(loan);
    }
}
