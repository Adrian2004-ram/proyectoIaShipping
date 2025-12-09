package com.iesvdm.shopping_cart.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Servicio que gestiona los cupones de descuento
 * Almacena cupones predefinidos en memoria
 */
@Service
public class CouponService {

    @Getter
    @AllArgsConstructor
    public static class Coupon {
        private String code;
        private String description;
        private String discountType; // PERCENTAGE o FIXED
        private BigDecimal discountValue;
    }

    private final Map<String, Coupon> coupons = new HashMap<>();

    public CouponService() {
        initializeCoupons();
    }

    /**
     * Inicializa los cupones disponibles
     */
    private void initializeCoupons() {
        coupons.put("DISCOUNT10", new Coupon("DISCOUNT10", "10% descuento en toda la compra", "PERCENTAGE", new BigDecimal("10")));
        coupons.put("DISCOUNT20", new Coupon("DISCOUNT20", "20% descuento en toda la compra", "PERCENTAGE", new BigDecimal("20")));
        coupons.put("MINUS5", new Coupon("MINUS5", "$5 de descuento", "FIXED", new BigDecimal("5")));
        coupons.put("MINUS10", new Coupon("MINUS10", "$10 de descuento", "FIXED", new BigDecimal("10")));
        coupons.put("FREESHIP", new Coupon("FREESHIP", "Envío gratis (descuento de $2.50)", "FIXED", new BigDecimal("2.50")));
        coupons.put("WELCOME5", new Coupon("WELCOME5", "5% de descuento para clientes nuevos", "PERCENTAGE", new BigDecimal("5")));
    }

    /**
     * Valida un código de cupón
     * @param code código del cupón
     * @return Optional con el cupón si es válido
     */
    public Optional<Coupon> validateCoupon(String code) {
        return Optional.ofNullable(coupons.get(code.toUpperCase()));
    }

    /**
     * Calcula el descuento basado en el cupón
     * @param coupon cupón a aplicar
     * @param totalAmount cantidad total antes del descuento
     * @return cantidad del descuento
     */
    public BigDecimal calculateDiscount(Coupon coupon, BigDecimal totalAmount) {
        if (coupon == null || totalAmount == null) {
            return BigDecimal.ZERO;
        }

        if ("PERCENTAGE".equals(coupon.getDiscountType())) {
            // Descuento porcentual
            BigDecimal percentage = coupon.getDiscountValue().divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
            BigDecimal discount = totalAmount.multiply(percentage);

            // Asegurar que el descuento no sea mayor que el total
            return discount.compareTo(totalAmount) > 0 ? totalAmount : discount;
        } else if ("FIXED".equals(coupon.getDiscountType())) {
            // Descuento fijo
            // Asegurar que el descuento no sea mayor que el total
            return coupon.getDiscountValue().compareTo(totalAmount) > 0 ? totalAmount : coupon.getDiscountValue();
        }

        return BigDecimal.ZERO;
    }
}

