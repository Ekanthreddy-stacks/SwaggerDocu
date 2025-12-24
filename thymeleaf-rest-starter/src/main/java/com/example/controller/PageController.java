
package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String login() {
        return "login";
    }

    @GetMapping("/user/form")
    public String userForm() {
        return "user_form";
    }

    @GetMapping("/user/list")
    public String userList() {
        return "user_list";
    }
}
