package com.merida.tecnm.mx.library.persistence;

import com.merida.tecnm.mx.library.domain.Loan;
import com.merida.tecnm.mx.library.domain.repository.LoanRepository;
import com.merida.tecnm.mx.library.persistence.crud.PrestamoCrudRepository;
import com.merida.tecnm.mx.library.persistence.crud.UsuarioCrudRepository;
import com.merida.tecnm.mx.library.persistence.mapper.LoanMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
public class PrestamoRepositoryImpl implements LoanRepository {
    private final PrestamoCrudRepository prestamoCrudRepository;
    private final UsuarioCrudRepository usuarioCrudRepository;
    private final LoanMapper loanMapper;

    public PrestamoRepositoryImpl(
            PrestamoCrudRepository prestamoCrudRepository,
            UsuarioCrudRepository usuarioCrudRepository,
            LoanMapper loanMapper
    ) {
        this.prestamoCrudRepository = prestamoCrudRepository;
        this.usuarioCrudRepository = usuarioCrudRepository;
        this.loanMapper = loanMapper;
    }

    @Override
    public List<Loan> getAll() {
        return StreamSupport.stream(prestamoCrudRepository.findAll().spliterator(), false)
                .map(loanMapper::toLoan)
                .toList();
    }

    @Override
    public Optional<Loan> getById(Integer id) {
        return prestamoCrudRepository.findById(id).map(loanMapper::toLoan);
    }

    @Override
    public List<Loan> getByUserId(Integer userId) {
        return prestamoCrudRepository.findByIdUsuario(userId).stream()
                .map(loanMapper::toLoan)
                .toList();
    }

    @Override
    public boolean userExists(Integer userId) {
        return usuarioCrudRepository.existsById(userId);
    }

    @Override
    public Loan save(Loan loan) {
        return loanMapper.toLoan(prestamoCrudRepository.save(loanMapper.toPrestamo(loan)));
    }
}
