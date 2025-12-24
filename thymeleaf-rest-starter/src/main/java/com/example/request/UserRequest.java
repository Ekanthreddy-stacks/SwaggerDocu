
package com.example.request;

public class UserRequest {
    private Long id;
    private String username;
    private Integer age;
    private String designation;
    private Integer increment; // percentage for salary increment

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public Integer getIncrement() { return increment; }
    public void setIncrement(Integer increment) { this.increment = increment; }
}
