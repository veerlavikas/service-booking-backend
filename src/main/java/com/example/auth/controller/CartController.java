package com.example.auth.controller;

import org.springframework.web.bind.annotation.RequestMapping;

import com.example.auth.dto.CartRequest;
import com.example.auth.model.Cart;
import com.example.auth.service.CartService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public Cart addToCart(Authentication auth, @RequestBody CartRequest request) {
        return cartService.addToCart(auth.getName(), request);
    }

    public CartController(CartService cartService) {
		super();
		this.cartService = cartService;
	}

	@GetMapping
    public Cart getCart(Authentication auth) {
        return cartService.getCart(auth.getName());
    }
}
