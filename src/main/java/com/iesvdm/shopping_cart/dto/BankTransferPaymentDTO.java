package com.iesvdm.shopping_cart.dto;

import lombok.*;

/**
 * DTO que representa los datos de pago por transferencia bancaria
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BankTransferPaymentDTO {

    @Builder.Default
    private String iban = "ES9121000418450200051332"; // IBAN simulado

    @Builder.Default
    private String bic = "BBVAESMMXXX"; // BIC simulado

    @Builder.Default
    private String accountHolder = "TIENDA ONLINE S.L.";

    @Builder.Default
    private String status = "PENDING"; // Estado simulado
}

