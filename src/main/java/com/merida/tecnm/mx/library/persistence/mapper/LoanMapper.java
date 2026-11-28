package com.merida.tecnm.mx.library.persistence.mapper;

import com.merida.tecnm.mx.library.domain.Loan;
import com.merida.tecnm.mx.library.persistence.entity.Prestamo;
import com.merida.tecnm.mx.library.persistence.entity.PrestamoDetalle;
import org.mapstruct.AfterMapping;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = LoanItemMapper.class)
public interface LoanMapper {
    @Mapping(target = "idPrestamo", source = "loanId")
    @Mapping(target = "idUsuario", source = "userId")
    @Mapping(target = "fechaPrestamo", source = "loanDate")
    @Mapping(target = "fechaDevolucionEstimada", source = "estimatedReturnDate")
    @Mapping(target = "estado", source = "status")
    @Mapping(target = "detalles", source = "items")
    @Mapping(target = "usuario", ignore = true)
    Prestamo toPrestamo(Loan loan);

    @InheritInverseConfiguration
    @Mapping(target = "items", source = "detalles")
    Loan toLoan(Prestamo prestamo);

    @AfterMapping
    default void linkDetails(@MappingTarget Prestamo prestamo) {
        if (prestamo.getDetalles() == null) {
            return;
        }
        for (PrestamoDetalle detalle : prestamo.getDetalles()) {
            detalle.setPrestamo(prestamo);
            if (detalle.getId() != null) {
                detalle.getId().setIdPrestamo(prestamo.getIdPrestamo());
            }
        }
    }
}
