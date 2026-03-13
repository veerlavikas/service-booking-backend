package com.example.auth.repository;
import com.example.auth.model.Order;
import com.example.auth.model.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByRazorpayOrderId(String razorpayOrderId);
    List<Order> findByUser(User user);
	List<Order> findByUserAndStatus(User u, String string);

}

