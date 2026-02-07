package edu.comillas.icai.git.pat.spring.practica2;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/carrito")
public class ControladorCarrito {

    // Almacén en memoria: La clave es el idCarrito y el valor es el objeto completo
    private final Map<String, ModeloCarrito> carritos = new HashMap<>();

    // CREATE - Crear un carrito
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ModeloCarrito crea(@Valid @RequestBody ModeloCarrito carritoNuevo) {
        carritos.put(carritoNuevo.idCarrito(), carritoNuevo);
        return carritoNuevo;
    }

    // READ - Obtener uno específico
    @GetMapping("/{id}")
    public ModeloCarrito obtiene(@PathVariable String id) {
        if (!carritos.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el carrrito que busca");
        }
        return carritos.get(id);
    }

    // UPDATE - Actualizar
    @PutMapping("/{id}")
    public ModeloCarrito actualiza(@PathVariable String id, @Valid @RequestBody ModeloCarrito carritoActualizado) {
        if (!carritos.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el carrito para actualizar");
        }
        carritos.put(id, carritoActualizado);
        return carritoActualizado;
    }

    // DELETE - Borrar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borra(@PathVariable String id) {
        carritos.remove(id);
    }
}
