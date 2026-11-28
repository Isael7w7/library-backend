package com.merida.tecnm.mx.library.persistence.mapper;

import com.merida.tecnm.mx.library.domain.LoanItem;
import com.merida.tecnm.mx.library.persistence.entity.PrestamoDetalle;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoanItemMapper {
    @Mapping(target = "id.idLibro", source = "bookId")
    @Mapping(target = "id.idPrestamo", ignore = true)
    @Mapping(target = "cantidad", source = "quantity")
    @Mapping(target = "prestamo", ignore = true)
    @Mapping(target = "libro", ignore = true)
    PrestamoDetalle toPrestamoDetalle(LoanItem item);

    @InheritInverseConfiguration
    LoanItem toLoanItem(PrestamoDetalle detalle);
}
