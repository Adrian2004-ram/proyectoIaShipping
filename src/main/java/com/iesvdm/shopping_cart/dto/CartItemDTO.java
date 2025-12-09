package com.iesvdm.shopping_cart.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO que representa un artículo en el carrito de compras
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemDTO {

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String productName;

    @NotNull(message = "El precio unitario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que 0")
    @DecimalMax(value = "999999.99", message = "El precio no puede exceder 999999.99")
    private BigDecimal unitPrice;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad debe ser mayor que 0")
    @Max(value = 999999, message = "La cantidad no puede exceder 999999")
    private Integer quantity;

    /**
     * Calcula el subtotal del artículo (unitPrice * quantity)
     */
    public BigDecimal getSubtotal() {
        if (unitPrice != null && quantity != null) {
            return unitPrice.multiply(new BigDecimal(quantity));
        }
        return BigDecimal.ZERO;
    }
}

