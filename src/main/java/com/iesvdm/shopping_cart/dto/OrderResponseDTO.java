package com.iesvdm.shopping_cart.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO que representa la respuesta final después de completar el pago
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDTO {

    private String orderId;

    private Boolean success;

    private String message;

    private LocalDateTime completedAt;

    private BigDecimal totalAmount;

    private String paymentMethod;

    private CheckoutDTO checkoutDetails;

    /**
     * Genera un ID de orden simulado
     */
    public static String generateOrderId() {
        String timestamp = String.valueOf(System.currentTimeMillis()).substring(6);
        String random = String.format("%05d", (int) (Math.random() * 10000));
        return "ORD-" + timestamp + "-" + random;
    }

    /**
     * Crea una respuesta exitosa
     */
    public static OrderResponseDTO success(BigDecimal totalAmount, String paymentMethod, CheckoutDTO checkoutDetails) {
        return OrderResponseDTO.builder()
                .orderId(generateOrderId())
                .success(true)
                .message("¡Pago completado exitosamente! Su orden ha sido confirmada.")
                .completedAt(LocalDateTime.now())
                .totalAmount(totalAmount)
                .paymentMethod(paymentMethod)
                .checkoutDetails(checkoutDetails)
                .build();
    }

    /**
     * Crea una respuesta fallida
     */
    public static OrderResponseDTO failure(String message) {
        return OrderResponseDTO.builder()
                .success(false)
                .message(message)
                .completedAt(LocalDateTime.now())
                .build();
    }
}

