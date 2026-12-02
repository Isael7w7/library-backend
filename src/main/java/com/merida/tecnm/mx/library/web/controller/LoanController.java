package com.merida.tecnm.mx.library.web.controller;

import com.merida.tecnm.mx.library.domain.Loan;
import com.merida.tecnm.mx.library.domain.service.LoanService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/loans")
@Tag(name = "Préstamos", description = "Operaciones de préstamos y sus detalles de libros")
@SecurityRequirement(name = "bearerAuth")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    @Operation(summary = "Listar préstamos", description = "Devuelve todos los préstamos con sus detalles.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamos obtenidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    public List<Loan> getAll() {
        return loanService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar préstamo", description = "Busca un préstamo y sus detalles por identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamo encontrado"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado")
    })
    public ResponseEntity<Loan> getById(
            @Parameter(name = "id", description = "Identificador del préstamo", in = ParameterIn.PATH, required = true, example = "1")
            @PathVariable Integer id
    ) {
        return loanService.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Listar préstamos por usuario", description = "Devuelve los préstamos asociados al usuario indicado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamos obtenidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    public List<Loan> getByUserId(
            @Parameter(name = "userId", description = "Identificador del usuario", in = ParameterIn.PATH, required = true, example = "1")
            @PathVariable Integer userId
    ) {
        return loanService.getByUserId(userId);
    }

    @PostMapping
    @Operation(
            summary = "Crear préstamo",
            description = "Crea el registro maestro del préstamo junto con sus detalles de libros y cantidades."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(mediaType = "application/json", examples = @ExampleObject(value = """
                    {
                      "userId": 1,
                      "estimatedReturnDate": "2026-12-15T18:00:00",
                      "items": [
                        {
                          "bookId": 1,
                          "quantity": 1
                        },
                        {
                          "bookId": 2,
                          "quantity": 2
                        }
                      ]
                    }
                    """))
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Préstamo y detalles creados"),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida o no se puede completar el préstamo"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "No existe el usuario o alguno de los libros indicados"),
            @ApiResponse(responseCode = "409", description = "Conflicto de integridad de datos o estado del recurso")
    })
    public ResponseEntity<Loan> create(@Valid @RequestBody Loan loan) {
        Loan saved = loanService.save(loan);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getLoanId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}/return")
    @Operation(
            summary = "Registrar devolución",
            description = "Marca como devuelto el préstamo indicado. No requiere cuerpo de solicitud."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Devolución registrada"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado"),
            @ApiResponse(responseCode = "409", description = "Conflicto de integridad de datos o estado del recurso")
    })
    public ResponseEntity<Loan> returnLoan(
            @Parameter(name = "id", description = "Identificador del préstamo", in = ParameterIn.PATH, required = true, example = "1")
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(loanService.returnLoan(id));
    }
}
