package com.iesvdm.shopping_cart.controller;

import com.iesvdm.shopping_cart.dto.*;
import com.iesvdm.shopping_cart.service.CartService;
import com.iesvdm.shopping_cart.service.CheckoutService;
import com.iesvdm.shopping_cart.service.CouponService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador principal para gestionar el carrito de compras y el proceso de checkout
 */
@Controller
public class ShoppingCart {

    @Autowired
    private CartService cartService;

    @Autowired
    private CheckoutService checkoutService;


    /**
     * Obtiene o inicializa el carrito en la sesión
     */
    private ShoppingCartDTO getCart(HttpSession session) {
        ShoppingCartDTO cart = (ShoppingCartDTO) session.getAttribute("cart");
        if (cart == null) {
            cart = new ShoppingCartDTO();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    /**
     * Obtiene o inicializa el checkout en la sesión
     */
    private CheckoutDTO getCheckout(HttpSession session) {
        CheckoutDTO checkout = (CheckoutDTO) session.getAttribute("checkout");
        if (checkout == null) {
            checkout = new CheckoutDTO();
            checkout.setCart(getCart(session));
            session.setAttribute("checkout", checkout);
        }
        return checkout;
    }

    /**
     * Página principal del carrito - PASO 1
     */
    @GetMapping("/cart")
    public String showCart(HttpSession session, Model model) {
        ShoppingCartDTO cart = getCart(session);
        model.addAttribute("cart", cart);
        model.addAttribute("newItem", new CartItemDTO());
        return "cart/index";
    }

    /**
     * Agregar un artículo al carrito
     */
    @PostMapping("/cart/add")
    public String addItem(@Valid @ModelAttribute("newItem") CartItemDTO item,
                         BindingResult bindingResult,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Por favor, complete correctamente los datos del producto.");
            return "redirect:/cart";
        }

        ShoppingCartDTO cart = getCart(session);
        cartService.addItem(cart, item);
        redirectAttributes.addFlashAttribute("success", "Producto agregado al carrito.");
        return "redirect:/cart";
    }

    /**
     * Actualizar la cantidad de un artículo
     */
    @PostMapping("/cart/update")
    public String updateQuantity(@RequestParam String productName,
                                 @RequestParam Integer quantity,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        ShoppingCartDTO cart = getCart(session);
        cartService.updateQuantity(cart, productName, quantity);
        redirectAttributes.addFlashAttribute("success", "Cantidad actualizada.");
        return "redirect:/cart";
    }

    /**
     * Eliminar un artículo del carrito
     */
    @PostMapping("/cart/remove")
    public String removeItem(@RequestParam String productName,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        ShoppingCartDTO cart = getCart(session);
        cartService.removeItem(cart, productName);
        redirectAttributes.addFlashAttribute("success", "Producto eliminado del carrito.");
        return "redirect:/cart";
    }

    /**
     * Aplicar un código de cupón
     */
    @PostMapping("/cart/apply-coupon")
    public String applyCoupon(@RequestParam String couponCode,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        ShoppingCartDTO cart = getCart(session);

        if (cartService.applyCoupon(cart, couponCode)) {
            redirectAttributes.addFlashAttribute("success", "Cupón '" + couponCode.toUpperCase() + "' aplicado correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("error", "El código de cupón '" + couponCode + "' no es válido.");
        }

        return "redirect:/cart";
    }

    /**
     * Eliminar el cupón aplicado
     */
    @PostMapping("/cart/remove-coupon")
    public String removeCoupon(HttpSession session, RedirectAttributes redirectAttributes) {
        ShoppingCartDTO cart = getCart(session);
        cartService.removeCoupon(cart);
        redirectAttributes.addFlashAttribute("success", "Cupón eliminado.");
        return "redirect:/cart";
    }

    /**
     * Proceder al checkout - redirige a dirección de facturación
     */
    @PostMapping("/cart/checkout")
    public String proceedToCheckout(HttpSession session, RedirectAttributes redirectAttributes) {
        ShoppingCartDTO cart = getCart(session);

        if (!cartService.validateCart(cart)) {
            redirectAttributes.addFlashAttribute("error", "El carrito está vacío. Agregue productos antes de continuar.");
            return "redirect:/cart";
        }

        CheckoutDTO checkout = getCheckout(session);
        checkout.setCart(cart);
        return "redirect:/checkout/addresses";
    }

    /**
     * Página de direcciones - PASO 2
     */
    @GetMapping("/checkout/addresses")
    public String showAddresses(HttpSession session, Model model) {
        CheckoutDTO checkout = getCheckout(session);

        if (checkout.getBillingAddress() == null) {
            checkout.setBillingAddress(new BillingAddressDTO());
        }
        if (checkout.getShippingAddress() == null) {
            checkout.setShippingAddress(new ShippingAddressDTO());
        }

        model.addAttribute("checkout", checkout);
        model.addAttribute("cart", checkout.getCart());
        return "cart/checkout-addresses";
    }

    /**
     * Guardar direcciones y proceder a pago
     */
    @PostMapping("/checkout/addresses")
    public String saveAddresses(@Valid @ModelAttribute("checkout") CheckoutDTO checkout,
                               BindingResult bindingResult,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        // Validar dirección de facturación
        if (bindingResult.hasFieldErrors("billingAddress")) {
            redirectAttributes.addFlashAttribute("error", "Por favor, complete correctamente la dirección de facturación.");
            return "redirect:/checkout/addresses";
        }

        // Validar dirección de envío
        if (!checkout.getUseSameAddress() && bindingResult.hasFieldErrors("shippingAddress")) {
            redirectAttributes.addFlashAttribute("error", "Por favor, complete correctamente la dirección de envío.");
            return "redirect:/checkout/addresses";
        }

        // Aplicar dirección de facturación a envío si es necesario
        checkout.applyBillingAddressToShipping();

        // Guardar en sesión
        session.setAttribute("checkout", checkout);
        redirectAttributes.addFlashAttribute("success", "Direcciones guardadas correctamente.");
        return "redirect:/checkout/payment";
    }

    /**
     * Página de pago - PASO 3
     */
    @GetMapping("/checkout/payment")
    public String showPayment(HttpSession session, Model model) {
        CheckoutDTO checkout = getCheckout(session);

        // Inicializar DTOs de pago si no existen
        if (checkout.getCardPayment() == null) {
            checkout.setCardPayment(new CardPaymentDTO());
        }
        if (checkout.getPaypalPayment() == null) {
            checkout.setPaypalPayment(new PayPalPaymentDTO());
        }
        if (checkout.getBankTransferPayment() == null) {
            checkout.setBankTransferPayment(new BankTransferPaymentDTO());
        }

        model.addAttribute("checkout", checkout);
        model.addAttribute("cart", checkout.getCart());
        return "cart/checkout-payment";
    }

    /**
     * Procesar el pago
     */
    @PostMapping("/checkout/payment")
    public String processPayment(@RequestParam String paymentMethod,
                                @ModelAttribute CardPaymentDTO cardPayment,
                                @ModelAttribute PayPalPaymentDTO paypalPayment,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        CheckoutDTO checkout = getCheckout(session);
        checkout.setPaymentMethod(paymentMethod);

        // Asignar datos de pago según el método seleccionado
        if ("CREDIT_CARD".equals(paymentMethod)) {
            if (cardPayment != null) {
                checkout.setCardPayment(cardPayment);
            }
        } else if ("PAYPAL".equals(paymentMethod)) {
            if (paypalPayment != null) {
                checkout.setPaypalPayment(paypalPayment);
            }
        } else if ("BANK_TRANSFER".equals(paymentMethod)) {
            checkout.setBankTransferPayment(new BankTransferPaymentDTO());
        }

        // Procesar pago
        OrderResponseDTO response = checkoutService.processPayment(checkout);

        if (response.getSuccess()) {
            session.setAttribute("orderResponse", response);
            return "redirect:/checkout/completed";
        } else {
            redirectAttributes.addFlashAttribute("error", response.getMessage());
            return "redirect:/checkout/payment";
        }
    }

    /**
     * Página de confirmación - PASO 4
     */
    @GetMapping("/checkout/completed")
    public String showCompletion(HttpSession session, Model model) {
        OrderResponseDTO response = (OrderResponseDTO) session.getAttribute("orderResponse");

        if (response == null) {
            return "redirect:/cart";
        }

        model.addAttribute("orderResponse", response);
        return "cart/checkout-completed";
    }

    /**
     * Limpiar carrito y reiniciar
     */
    @PostMapping("/cart/clear")
    public String clearCart(HttpSession session, RedirectAttributes redirectAttributes) {
        ShoppingCartDTO cart = getCart(session);
        cartService.clearCart(cart);
        session.removeAttribute("checkout");
        session.removeAttribute("orderResponse");
        redirectAttributes.addFlashAttribute("success", "Carrito vaciado.");
        return "redirect:/cart";
    }

    /**
     * Iniciar una nueva compra desde la página de confirmación
     */
    @PostMapping("/cart/new-order")
    public String newOrder(HttpSession session) {
        session.removeAttribute("cart");
        session.removeAttribute("checkout");
        session.removeAttribute("orderResponse");
        return "redirect:/cart";
    }
}

