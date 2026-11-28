package com.merida.tecnm.mx.library.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PrestamoDetallePK implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "id_prestamo")
    private Integer idPrestamo;

    @Column(name = "id_libro")
    private Integer idLibro;

    public Integer getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(Integer idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Integer getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Integer idLibro) {
        this.idLibro = idLibro;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrestamoDetallePK that)) {
            return false;
        }
        return Objects.equals(idPrestamo, that.idPrestamo) && Objects.equals(idLibro, that.idLibro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPrestamo, idLibro);
    }
}
