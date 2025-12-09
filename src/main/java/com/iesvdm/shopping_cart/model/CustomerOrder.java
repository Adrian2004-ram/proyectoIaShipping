package com.iesvdm.shopping_cart.model;

import lombok.*;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa una orden de compra de cliente
 * Almacena información de transacciones, facturación y envío
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerOrder {

    @Positive(message = "El ID debe ser un número positivo")
    private Long id;

    @NotBlank(message = "El número de orden es obligatorio")
    @Size(min = 5, max = 50, message = "El número de orden debe tener entre 5 y 50 caracteres")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "El número de orden solo puede contener letras mayúsculas, números y guiones")
    private String orderNumber;

    @PastOrPresent(message = "La fecha de creación no puede ser en el futuro")
    private LocalDateTime createdAt;

    @NotBlank(message = "El estado de la orden es obligatorio")
    @Pattern(regexp = "^(PENDING|SHIPPED|COMPLETED|CANCELLED)$", message = "El estado debe ser PENDING, SHIPPED, COMPLETED o CANCELLED")
    private String status;

    @NotNull(message = "El total bruto es obligatorio")
    @DecimalMin(value = "0.0", message = "El total bruto no puede ser negativo")
    @DecimalMax(value = "999999999.99", message = "El total bruto no puede exceder 999999999.99")
    private BigDecimal grossTotal;

    @NotNull(message = "El descuento total es obligatorio")
    @DecimalMin(value = "0.0", message = "El descuento no puede ser negativo")
    @DecimalMax(value = "999999999.99", message = "El descuento no puede exceder 999999999.99")
    private BigDecimal discountTotal;

    @NotNull(message = "El total final es obligatorio")
    @DecimalMin(value = "0.0", message = "El total final no puede ser negativo")
    @DecimalMax(value = "999999999.99", message = "El total final no puede exceder 999999999.99")
    private BigDecimal finalTotal;

    @Valid
    private Coupon coupon;

    @NotBlank(message = "El método de pago es obligatorio")
    @Pattern(regexp = "^(CREDIT_CARD|PAYPAL|DEBIT_CARD|BANK_TRANSFER)$", message = "Método de pago no válido")
    private String paymentMethod;

    @NotBlank(message = "El estado de pago es obligatorio")
    @Pattern(regexp = "^(PENDING|PAID|FAILED|REFUNDED)$", message = "El estado de pago debe ser PENDING, PAID, FAILED o REFUNDED")
    private String paymentStatus;

    @Size(max = 100, message = "El país de pago no puede exceder 100 caracteres")
    private String paymentCountry;

    @NotBlank(message = "El nombre de facturación es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String billingName;

    @Size(max = 50, message = "El ID fiscal no puede exceder 50 caracteres")
    private String billingTaxId;

    @Size(max = 255, message = "La calle no puede exceder 255 caracteres")
    private String billingStreet;

    @Size(max = 100, message = "La ciudad no puede exceder 100 caracteres")
    private String billingCity;

    @Size(max = 20, message = "El código postal no puede exceder 20 caracteres")
    @Pattern(regexp = "^[0-9]{4,5}$|^[A-Z]{1,2}[0-9]{1,2} ?[0-9][A-Z]{2}$", message = "Formato de código postal no válido")
    private String billingPostalCode;

    @Size(max = 100, message = "El país no puede exceder 100 caracteres")
    private String billingCountry;

    @NotBlank(message = "El nombre de envío es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String shippingName;

    @Size(max = 255, message = "La calle no puede exceder 255 caracteres")
    private String shippingStreet;

    @Size(max = 100, message = "La ciudad no puede exceder 100 caracteres")
    private String shippingCity;

    @Size(max = 20, message = "El código postal no puede exceder 20 caracteres")
    @Pattern(regexp = "^[0-9]{4,5}$|^[A-Z]{1,2}[0-9]{1,2} ?[0-9][A-Z]{2}$", message = "Formato de código postal no válido")
    private String shippingPostalCode;

    @Size(max = 100, message = "El país de envío no puede exceder 100 caracteres")
    private String shippingCountry;

    @Valid
    @Builder.Default
    private List<OrderItem> orderItems = new ArrayList<>();
}

