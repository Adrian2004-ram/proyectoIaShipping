package com.iesvdm.shopping_cart.service;

import com.iesvdm.shopping_cart.dto.CartItemDTO;
import com.iesvdm.shopping_cart.dto.ShoppingCartDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Servicio que gestiona la lógica del carrito de compras
 */
@Service
public class CartService {

    @Autowired
    private CouponService couponService;

    /**
     * Agrega un artículo al carrito
     */
    public void addItem(ShoppingCartDTO cart, CartItemDTO item) {
        if (item != null && item.getProductName() != null && item.getUnitPrice() != null && item.getQuantity() != null) {
            cart.addItem(item);
        }
    }

    /**
     * Elimina un artículo del carrito
     */
    public void removeItem(ShoppingCartDTO cart, String productName) {
        if (productName != null && !productName.isBlank()) {
            cart.removeItem(productName);
        }
    }

    /**
     * Actualiza la cantidad de un artículo
     */
    public void updateQuantity(ShoppingCartDTO cart, String productName, Integer quantity) {
        if (productName != null && !productName.isBlank() && quantity != null && quantity > 0) {
            cart.updateItemQuantity(productName, quantity);
        }
    }

    /**
     * Aplica un código de cupón al carrito
     */
    public boolean applyCoupon(ShoppingCartDTO cart, String couponCode) {
        if (couponCode == null || couponCode.isBlank()) {
            cart.setAppliedCouponCode(null);
            cart.setCouponDiscount(BigDecimal.ZERO);
            return false;
        }

        var coupon = couponService.validateCoupon(couponCode);

        if (coupon.isPresent()) {
            BigDecimal discount = couponService.calculateDiscount(coupon.get(), cart.getGrossTotal());
            cart.setAppliedCouponCode(couponCode.toUpperCase());
            cart.setCouponDiscount(discount);
            return true;
        }

        // Cupón inválido
        cart.setAppliedCouponCode(null);
        cart.setCouponDiscount(BigDecimal.ZERO);
        return false;
    }

    /**
     * Elimina el cupón aplicado
     */
    public void removeCoupon(ShoppingCartDTO cart) {
        cart.setAppliedCouponCode(null);
        cart.setCouponDiscount(BigDecimal.ZERO);
    }

    /**
     * Vacía el carrito
     */
    public void clearCart(ShoppingCartDTO cart) {
        cart.clear();
    }

    /**
     * Valida que el carrito no esté vacío
     */
    public boolean validateCart(ShoppingCartDTO cart) {
        return cart != null && !cart.isEmpty();
    }
}

