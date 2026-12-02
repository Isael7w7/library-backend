package com.merida.tecnm.mx.library.web.controller;

import com.merida.tecnm.mx.library.domain.Book;
import com.merida.tecnm.mx.library.domain.service.BookService;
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
import org.springframework.web.bind.annotation.DeleteMapping;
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
@RequestMapping("/books")
@Tag(name = "Libros", description = "Operaciones para consultar y administrar libros")
@SecurityRequirement(name = "bearerAuth")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    @Operation(summary = "Listar libros", description = "Devuelve todos los libros registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libros obtenidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    public List<Book> findAll() {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar libro", description = "Busca un libro por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro encontrado"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    public ResponseEntity<Book> findById(
            @Parameter(name = "id", description = "Identificador del libro", in = ParameterIn.PATH, required = true, example = "1")
            @PathVariable Integer id
    ) {
        return bookService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear libro", description = "Registra un libro nuevo en una categoría existente.")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(mediaType = "application/json", examples = @ExampleObject(value = """
                    {
                      "titulo": "Cien años de soledad",
                      "autor": "Gabriel García Márquez",
                      "isbn": "9780307474728",
                      "stock": 10,
                      "activo": true,
                      "idCategoria": 1
                    }
                    """))
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Libro creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @ApiResponse(responseCode = "409", description = "Conflicto de integridad de datos o estado del recurso")
    })
    public ResponseEntity<Book> create(@RequestBody Book book) {
        Book saved = bookService.save(book);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getIdLibro())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar libro", description = "Actualiza los datos de un libro existente.")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(mediaType = "application/json", examples = @ExampleObject(value = """
                    {
                      "titulo": "Cien años de soledad",
                      "autor": "Gabriel García Márquez",
                      "isbn": "9780307474728",
                      "stock": 12,
                      "activo": true,
                      "idCategoria": 1
                    }
                    """))
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado"),
            @ApiResponse(responseCode = "409", description = "Conflicto de integridad de datos o estado del recurso")
    })
    public ResponseEntity<Book> update(
            @Parameter(name = "id", description = "Identificador del libro", in = ParameterIn.PATH, required = true, example = "1")
            @PathVariable Integer id,
            @RequestBody Book book
    ) {
        if (bookService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        book.setIdLibro(id);
        return ResponseEntity.ok(bookService.save(book));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar libro", description = "Elimina un libro por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Libro eliminado"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado"),
            @ApiResponse(responseCode = "409", description = "Conflicto de integridad de datos o estado del recurso")
    })
    public ResponseEntity<Void> delete(
            @Parameter(name = "id", description = "Identificador del libro", in = ParameterIn.PATH, required = true, example = "1")
            @PathVariable Integer id
    ) {
        return bookService.deleteById(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
