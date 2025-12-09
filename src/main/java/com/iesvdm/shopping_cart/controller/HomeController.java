package com.iesvdm.shopping_cart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador para la página de inicio de la aplicación
 */
@Controller
public class HomeController {

    /**
     * Página de inicio
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }
}

