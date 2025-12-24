
package com.example.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.UserEntity;
import com.example.repository.JavaRepository;
import com.example.request.UserRequest;

@RestController
@RequestMapping("/user")
public class UserController {

    private final JavaRepository repository;

    public UserController(JavaRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/create")
    public ResponseEntity<UserEntity> createUser(@RequestBody UserRequest request) {
        UserEntity entity = new UserEntity();
        if (request.getAge() >= 20 && request.getAge() <= 60) {
            entity.setAge(request.getAge());
        }
        entity.setDesignation(request.getDesignation());
        int salary = baseSalaryFor(request.getDesignation());
        entity.setSalary(salary);
        entity.setUsername(request.getUsername());
        UserEntity save = repository.save(entity);
        return new ResponseEntity<>(save, HttpStatus.CREATED);
    }

    @GetMapping("/display")
    public List<UserEntity> getUserlist() {
        return repository.findAll();
    }

    @PostMapping("/display/user")
    public ResponseEntity<UserEntity> getUser(@RequestBody UserRequest request) {
        return repository.findById(request.getId())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/exist")
    public String existApplication() {
        return "Thank You For Using This Application";
    }

    @PostMapping("/salaryIncrement")
    public ResponseEntity<UserEntity> salaryIncrement(@RequestBody UserRequest request) {
        UserEntity user = repository.findById(request.getId()).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        if (request.getIncrement() >= 1 && request.getIncrement() <= 10) {
            BigDecimal base = BigDecimal.valueOf(user.getSalary());
            BigDecimal percent = BigDecimal.valueOf(request.getIncrement());
            BigDecimal incrementAmount = base.multiply(percent).divide(BigDecimal.valueOf(100));
            BigDecimal newSalary = base.add(incrementAmount);
            user.setIncreamentSalary(newSalary);
        }
        UserEntity save = repository.save(user);
        return ResponseEntity.ok(save);
    }

    private static int baseSalaryFor(String designation) {
        if (designation == null) return 0;
        switch (designation.toLowerCase()) {
            case "p":
                return 20000;
            case "m":
                return 25000;
            case "t":
                return 15000;
            default:
                return 0;
        }
    }
}
