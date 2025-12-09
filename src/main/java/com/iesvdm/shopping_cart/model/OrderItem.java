package com.iesvdm.shopping_cart.model;

import lombok.*;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.math.BigDecimal;

/**
 * Entidad que representa un artículo dentro de una orden de compra
 * Almacena información detallada de productos incluidos en cada orden
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItem {

    @Positive(message = "El ID debe ser un número positivo")
    private Long id;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String productName;

    @NotNull(message = "El precio unitario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio unitario debe ser mayor que 0")
    @DecimalMax(value = "999999.99", message = "El precio unitario no puede exceder 999999.99")
    private BigDecimal unitPrice;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad debe ser mayor que 0")
    @Max(value = 999999, message = "La cantidad no puede exceder 999999")
    private Integer quantity;

    @DecimalMin(value = "0.0", message = "El total de línea no puede ser negativo")
    @DecimalMax(value = "999999999.99", message = "El total de línea no puede exceder 999999999.99")
    private BigDecimal lineTotal;

    @NotNull(message = "La orden es obligatoria")
    @Valid
    private CustomerOrder customerOrder;

    @Valid
    private Product product;

    /**
     * Calcula el total de la línea multiplicando unitPrice * quantity
     * @return BigDecimal con el total de la línea
     */
    public BigDecimal calculateLineTotal() {
        if (unitPrice != null && quantity != null) {
            return unitPrice.multiply(new BigDecimal(quantity));
        }
        return BigDecimal.ZERO;
    }
}

