package com.iesvdm.shopping_cart.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO que representa el carrito de compras completo
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShoppingCartDTO {

    @Builder.Default
    private List<CartItemDTO> items = new ArrayList<>();

    private String appliedCouponCode;

    @Builder.Default
    private BigDecimal couponDiscount = BigDecimal.ZERO;

    /**
     * Calcula el total bruto (suma de subtotales)
     */
    public BigDecimal getGrossTotal() {
        return items.stream()
                .map(CartItemDTO::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Calcula el total final (total bruto - descuento de cupón)
     */
    public BigDecimal getFinalTotal() {
        BigDecimal gross = getGrossTotal();
        return gross.subtract(couponDiscount.compareTo(BigDecimal.ZERO) > 0 ? couponDiscount : BigDecimal.ZERO);
    }

    /**
     * Agrega un artículo al carrito o aumenta su cantidad si ya existe
     */
    public void addItem(CartItemDTO item) {
        items.stream()
                .filter(i -> i.getProductName().equalsIgnoreCase(item.getProductName()))
                .findFirst()
                .ifPresentOrElse(
                        existingItem -> existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity()),
                        () -> items.add(item)
                );
    }

    /**
     * Elimina un artículo del carrito por nombre
     */
    public void removeItem(String productName) {
        items.removeIf(item -> item.getProductName().equalsIgnoreCase(productName));
    }

    /**
     * Actualiza la cantidad de un artículo
     */
    public void updateItemQuantity(String productName, Integer newQuantity) {
        if (newQuantity <= 0) {
            removeItem(productName);
        } else {
            items.stream()
                    .filter(i -> i.getProductName().equalsIgnoreCase(productName))
                    .findFirst()
                    .ifPresent(item -> item.setQuantity(newQuantity));
        }
    }

    /**
     * Vacía el carrito
     */
    public void clear() {
        items.clear();
        appliedCouponCode = null;
        couponDiscount = BigDecimal.ZERO;
    }

    /**
     * Retorna la cantidad total de artículos en el carrito
     */
    public Integer getTotalItems() {
        return items.stream()
                .mapToInt(CartItemDTO::getQuantity)
                .sum();
    }

    /**
     * Verifica si el carrito está vacío
     */
    public Boolean isEmpty() {
        return items.isEmpty();
    }
}

