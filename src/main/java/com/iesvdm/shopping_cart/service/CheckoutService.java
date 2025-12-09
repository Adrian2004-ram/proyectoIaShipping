package com.iesvdm.shopping_cart.service;

import com.iesvdm.shopping_cart.dto.CheckoutDTO;
import com.iesvdm.shopping_cart.dto.OrderResponseDTO;
import org.springframework.stereotype.Service;


/**
 * Servicio que gestiona la lógica del checkout y la simulación de pagos
 */
@Service
public class CheckoutService {

    /**
     * Procesa el pago de forma simulada
     */
    public OrderResponseDTO processPayment(CheckoutDTO checkout) {
        // Validar que el checkout tenga toda la información requerida
        if (checkout == null || checkout.getCart() == null || checkout.getCart().isEmpty()) {
            return OrderResponseDTO.failure("El carrito está vacío. No se puede procesar el pago.");
        }

        if (checkout.getBillingAddress() == null || checkout.getShippingAddress() == null) {
            return OrderResponseDTO.failure("Faltan direcciones de facturación o envío.");
        }

        if (checkout.getPaymentMethod() == null || checkout.getPaymentMethod().isBlank()) {
            return OrderResponseDTO.failure("Debe seleccionar un método de pago.");
        }

        // Simular procesamiento de pago según el método
        switch (checkout.getPaymentMethod()) {
            case "CREDIT_CARD":
                return processCardPayment(checkout);
            case "PAYPAL":
                return processPayPalPayment(checkout);
            case "BANK_TRANSFER":
                return processBankTransferPayment(checkout);
            default:
                return OrderResponseDTO.failure("Método de pago no soportado.");
        }
    }

    /**
     * Procesa el pago con tarjeta de crédito (simulado)
     */
    private OrderResponseDTO processCardPayment(CheckoutDTO checkout) {
        // Validar datos de tarjeta
        if (checkout.getCardPayment() == null) {
            return OrderResponseDTO.failure("Faltan datos de la tarjeta de crédito.");
        }

        // Simular validación: rechazar si el número contiene "4000000000000002"
        String cardNumber = checkout.getCardPayment().getCardNumber();
        if (cardNumber != null && cardNumber.endsWith("0002")) {
            return OrderResponseDTO.failure("La transacción fue rechazada. Verifique los datos de su tarjeta.");
        }

        // Si no, simular éxito
        return OrderResponseDTO.success(
                checkout.getCart().getFinalTotal(),
                "TARJETA DE CRÉDITO",
                checkout
        );
    }

    /**
     * Procesa el pago con PayPal (simulado)
     */
    private OrderResponseDTO processPayPalPayment(CheckoutDTO checkout) {
        // Validar datos de PayPal
        if (checkout.getPaypalPayment() == null || checkout.getPaypalPayment().getPaypalEmail() == null) {
            return OrderResponseDTO.failure("Faltan datos de PayPal.");
        }

        // Simular éxito
        return OrderResponseDTO.success(
                checkout.getCart().getFinalTotal(),
                "PAYPAL",
                checkout
        );
    }

    /**
     * Procesa el pago por transferencia bancaria (simulado)
     */
    private OrderResponseDTO processBankTransferPayment(CheckoutDTO checkout) {
        // Validar datos de transferencia
        if (checkout.getBankTransferPayment() == null) {
            return OrderResponseDTO.failure("Faltan datos de transferencia bancaria.");
        }

        // Simular éxito con estado pendiente
        OrderResponseDTO response = OrderResponseDTO.success(
                checkout.getCart().getFinalTotal(),
                "TRANSFERENCIA BANCARIA",
                checkout
        );
        response.setMessage("Transferencia iniciada. El estado de su orden es PENDIENTE. " +
                "Por favor transfiera el importe al IBAN mostrado.");
        response.setSuccess(true);

        return response;
    }
}

