package com.iesvdm.shopping_cart.dto;

import lombok.*;
import jakarta.validation.constraints.*;

/**
 * DTO que representa la dirección de envío
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShippingAddressDTO {

    @NotBlank(message = "El nombre de envío es obligatorio")
    @Size(min = 3, max = 255, message = "El nombre debe tener entre 3 y 255 caracteres")
    private String recipientName;

    @NotBlank(message = "La calle de envío es obligatoria")
    @Size(min = 3, max = 255, message = "La calle debe tener entre 3 y 255 caracteres")
    private String street;

    @NotBlank(message = "La ciudad de envío es obligatoria")
    @Size(min = 2, max = 100, message = "La ciudad debe tener entre 2 y 100 caracteres")
    private String city;

    @NotBlank(message = "El código postal es obligatorio")
    @Size(min = 3, max = 20, message = "El código postal debe tener entre 3 y 20 caracteres")
    private String postalCode;

    @NotBlank(message = "El país de envío es obligatorio")
    @Size(min = 2, max = 100, message = "El país debe tener entre 2 y 100 caracteres")
    private String country;
}

