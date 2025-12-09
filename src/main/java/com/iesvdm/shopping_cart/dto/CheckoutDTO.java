package com.iesvdm.shopping_cart.dto;

import lombok.*;
import jakarta.validation.constraints.*;

/**
 * DTO que representa la información completa del checkout
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CheckoutDTO {

    private ShoppingCartDTO cart;

    private BillingAddressDTO billingAddress;

    private ShippingAddressDTO shippingAddress;

    @Builder.Default
    private Boolean useSameAddress = false;

    @NotBlank(message = "El método de pago es obligatorio")
    @Pattern(regexp = "^(CREDIT_CARD|PAYPAL|BANK_TRANSFER)$", message = "Método de pago no válido")
    private String paymentMethod;

    private CardPaymentDTO cardPayment;

    private PayPalPaymentDTO paypalPayment;

    private BankTransferPaymentDTO bankTransferPayment;

    /**
     * Aplica la dirección de facturación como dirección de envío
     */
    public void applyBillingAddressToShipping() {
        if (useSameAddress && billingAddress != null) {
            shippingAddress = ShippingAddressDTO.builder()
                    .recipientName(billingAddress.getFullName())
                    .street(billingAddress.getStreet())
                    .city(billingAddress.getCity())
                    .postalCode(billingAddress.getPostalCode())
                    .country(billingAddress.getCountry())
                    .build();
        }
    }
}

