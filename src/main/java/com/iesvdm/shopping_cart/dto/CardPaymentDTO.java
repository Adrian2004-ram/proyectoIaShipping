package com.iesvdm.shopping_cart.dto;

import lombok.*;
import jakarta.validation.constraints.*;

/**
 * DTO que representa los datos de pago por tarjeta de crédito
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CardPaymentDTO {

    @NotBlank(message = "El número de tarjeta es obligatorio")
    @Size(min = 13, max = 19, message = "El número de tarjeta debe tener entre 13 y 19 dígitos")
    @Pattern(regexp = "^[0-9]+$", message = "El número de tarjeta solo puede contener dígitos")
    private String cardNumber;

    @NotBlank(message = "El nombre del titular es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String cardholderName;

    @NotBlank(message = "La fecha de expiración es obligatoria")
    @Pattern(regexp = "^(0[1-9]|1[0-2])/\\d{2}$", message = "La fecha debe estar en formato MM/YY")
    private String expirationDate;

    @NotBlank(message = "El CVV es obligatorio")
    @Size(min = 3, max = 4, message = "El CVV debe tener 3 o 4 dígitos")
    @Pattern(regexp = "^[0-9]+$", message = "El CVV solo puede contener dígitos")
    private String cvv;
}

