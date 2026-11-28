package com.merida.tecnm.mx.library.domain.repository;

import com.merida.tecnm.mx.library.domain.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    List<Loan> getAll();

    Optional<Loan> getById(Integer id);

    List<Loan> getByUserId(Integer userId);

    boolean userExists(Integer userId);

    Loan save(Loan loan);
}
