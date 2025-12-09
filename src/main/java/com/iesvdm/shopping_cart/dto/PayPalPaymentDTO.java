package com.iesvdm.shopping_cart.dto;

import lombok.*;
import jakarta.validation.constraints.*;

/**
 * DTO que representa los datos de pago por PayPal
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PayPalPaymentDTO {

    @NotBlank(message = "El email de PayPal es obligatorio")
    @Email(message = "El email debe ser válido")
    @Size(max = 255, message = "El email no puede exceder 255 caracteres")
    private String paypalEmail;
}

