package com.iesvdm.shopping_cart.model;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que representa un cupón de descuento en el sistema
 * Almacena información sobre códigos promocionales y sus descuentos asociados
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Coupon {

    @Positive(message = "El ID debe ser un número positivo")
    private Long id;

    @NotBlank(message = "El código del cupón es obligatorio")
    @Size(min = 2, max = 50, message = "El código debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[A-Z0-9_-]+$", message = "El código solo puede contener letras mayúsculas, números, guiones y guiones bajos")
    private String code;

    @Size(max = 255, message = "La descripción no puede exceder 255 caracteres")
    private String description;

    @NotNull(message = "El descuento es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El descuento debe ser mayor que 0")
    @DecimalMax(value = "99999.99", message = "El descuento no puede exceder 99999.99")
    private BigDecimal discount;

    @NotBlank(message = "El tipo de descuento es obligatorio")
    @Pattern(regexp = "^(PERCENTAGE|FIXED)$", message = "El tipo de descuento debe ser PERCENTAGE o FIXED")
    private String discountType;

    @NotNull(message = "El valor del descuento es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El valor del descuento debe ser mayor que 0")
    @DecimalMax(value = "100.0", message = "Para porcentajes, el valor no puede exceder 100")
    private BigDecimal discountValue;

    @NotNull(message = "El estado activo es obligatorio")
    @Builder.Default
    private Boolean active = true;

    @Future(message = "La fecha de inicio debe ser en el futuro")
    private LocalDateTime validFrom;

    @Future(message = "La fecha de fin debe ser en el futuro")
    private LocalDateTime validTo;
}

