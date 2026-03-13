package com.example.auth.controller;

import com.example.auth.model.Order;
import com.example.auth.model.User;
import com.example.auth.repository.OrderRepository;
import com.example.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/order")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private UserRepository userRepo;

    // Create order before payment
    @PostMapping("/create")
    public Order createOrder(@RequestBody Map<String, Object> body) {
        String email = body.get("email").toString();
        double amount = Double.parseDouble(body.get("amount").toString());

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(amount);
        order.setStatus("CREATED");
        order.setCreatedAt(LocalDateTime.now());

        return orderRepo.save(order);
    }

    // My Bookings (only PAID orders)
    @GetMapping("/my")
    public List<Order> myOrders(Principal p) {
        System.out.println("LOGGED EMAIL = " + p.getName());
        User u = userRepo.findByEmail(p.getName()).orElseThrow();
        System.out.println("LOGGED USER ID = " + u.getId());
        return orderRepo.findByUserAndStatus(u, "PAID");
    }


}
