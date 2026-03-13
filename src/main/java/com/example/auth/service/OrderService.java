package com.example.auth.service;

import com.example.auth.model.*;
import com.example.auth.model.OrderItem;
import com.example.auth.model.User;
import com.example.auth.repository.CartRepository;
import com.example.auth.repository.OrderRepository;
import com.example.auth.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, CartRepository cartRepository, UserRepository userRepository) {
		super();
		this.orderRepository = orderRepository;
		this.cartRepository = cartRepository;
		this.userRepository = userRepository;
	}

	public Order placeOrder(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        Order order = new Order();
        order.setUser(user);
        order.setStatus("CONFIRMED");
        order.setCreatedAt(LocalDateTime.now());

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;

        for (CartItem cartItem : cart.getItems()) {
            OrderItem item = new OrderItem();
            item.setServiceName(cartItem.getService().getName());
            item.setPrice(cartItem.getService().getPrice());
            item.setQuantity(cartItem.getQuantity());
            

            total += item.getPrice() * item.getQuantity();
            orderItems.add(item);
        }

        order.setTotalAmount(total);
        order.setItems(orderItems);

        cartRepository.delete(cart);
        return orderRepository.save(order);
    }

    public Order createOrder(User u, Cart cart, String razorpayOrderId) {
        Order o = new Order();
        o.setUser(u);
        o.setRazorpayOrderId(razorpayOrderId);
        o.setStatus("CREATED");
        o.setCreatedAt(LocalDateTime.now());
        return orderRepository.save(o);
    }

    public void markPaid(String orderId, String paymentId) {
        Order o = orderRepository.findByRazorpayOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        o.setPaymentId(paymentId);
        o.setStatus("PAID");
        orderRepository.save(o);
    }

    public List<Order> getOrders(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByUser(user);
    }
}
