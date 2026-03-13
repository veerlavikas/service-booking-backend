package com.example.auth.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

import com.example.auth.model.Address;
import com.example.auth.model.User;
import com.example.auth.repository.AddressRepository;
import com.example.auth.repository.UserRepository;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    @Autowired private AddressRepository repo;
    @Autowired private UserRepository userRepo;

    @PostMapping
    public Address add(@RequestBody Address a, Principal p){
        User u = userRepo.findByEmail(p.getName()).orElseThrow();
        a.setUser(u);
        return repo.save(a);
    }

    @GetMapping
    public List<Address> list(Principal p){
        User u = userRepo.findByEmail(p.getName()).orElseThrow();
        return repo.findByUserId(u.getId());
    }
}
