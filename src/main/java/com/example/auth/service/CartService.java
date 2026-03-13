package com.example.auth.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.auth.dto.CartRequest;
import com.example.auth.model.Cart;
import com.example.auth.model.*;
import com.example.auth.model.User;
import com.example.auth.repository.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ServiceRepository serviceRepository;
    private final UserRepository userRepository;
    

    public CartService(CartRepository cartRepository, ServiceRepository serviceRepository,
			UserRepository userRepository) {
		super();
		this.cartRepository = cartRepository;
		this.serviceRepository = serviceRepository;
		this.userRepository = userRepository;
	}

	public Cart addToCart(String email, CartRequest request) {

        User user = userRepository.findByEmail(email).orElseThrow();
        Cart cart = cartRepository.findByUser(user).orElse(new Cart());

        cart.setUser(user);

        ServiceItem service = serviceRepository.findById(request.getServiceId()).orElseThrow();

        Optional<CartItem> existing =
                cart.getItems().stream()
                        .filter(i -> i.getService().getId().equals(service.getId()))
                        .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(request.getQuantity());
        } else {
            CartItem item = new CartItem();
            item.setService(service);
            item.setQuantity(request.getQuantity());
            cart.getItems().add(item);
        }

        return cartRepository.save(cart);
    }

    public Cart getCart(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return cartRepository.findByUser(user).orElse(null);
    }
}
