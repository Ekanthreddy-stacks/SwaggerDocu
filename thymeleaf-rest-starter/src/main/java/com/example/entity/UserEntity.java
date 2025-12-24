
package com.example.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private Integer age;

    private String designation;

    private Integer salary;

    // Keeping the original field name as in your code (typo intentional)
    private BigDecimal increamentSalary;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public Integer getSalary() { return salary; }
    public void setSalary(Integer salary) { this.salary = salary; }

    public BigDecimal getIncreamentSalary() { return increamentSalary; }
    public void setIncreamentSalary(BigDecimal increamentSalary) { this.increamentSalary = increamentSalary; }
}
