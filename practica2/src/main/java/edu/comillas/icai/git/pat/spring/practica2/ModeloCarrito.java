package edu.comillas.icai.git.pat.spring.practica2;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ModeloCarrito(
        @NotBlank(message = "El ID del carrito es obligatorio")
        String idCarrito,

        @NotBlank(message = "El ID del artículo es obligatorio")
        String idArticulo,

        @NotBlank(message = "La descripción no puede estar vacía")
        String descripcion,

        @NotNull(message = "Las unidades no pueden ser nulas")
        @Min(value = 1, message = "Debe haber al menos 1 unidad")
        Integer unidades,

        @NotNull(message = "El precio no puede ser nulo")
        @Min(value = 0, message = "El precio no puede ser negativo")
        Double precioFinal
) {}
