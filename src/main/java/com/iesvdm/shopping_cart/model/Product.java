package com.iesvdm.shopping_cart.model;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * Entidad que representa un producto en el catálogo del sistema
 * Almacena información de artículos disponibles para compra
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    @Positive(message = "El ID debe ser un número positivo")
    private Long id;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String name;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que 0")
    @DecimalMax(value = "999999.99", message = "El precio no puede exceder 999999.99")
    private BigDecimal price;

    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    private String description;

    @NotNull(message = "El estado activo es obligatorio")
    @Builder.Default
    private Boolean active = true;
}

