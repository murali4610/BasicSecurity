package com.springsecurity.springsecurity.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping(" ")
    public String getName(HttpServletRequest request){
        return "welcome to api"+request.getSession().getId();
    }
}
