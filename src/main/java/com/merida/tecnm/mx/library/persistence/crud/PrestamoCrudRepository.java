package com.merida.tecnm.mx.library.persistence.crud;

import com.merida.tecnm.mx.library.persistence.entity.Prestamo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PrestamoCrudRepository extends CrudRepository<Prestamo, Integer> {
    List<Prestamo> findByIdUsuario(Integer idUsuario);
}
