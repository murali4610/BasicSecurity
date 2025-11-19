package com.springsecurity.springsecurity.Controller;

import com.springsecurity.springsecurity.Entity.UsersInformtion;
import com.springsecurity.springsecurity.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/Regiser")
    public ResponseEntity<UsersInformtion> saveUsers(@RequestBody UsersInformtion usersInformtion){
        UsersInformtion usersInformtion1 =userService.regiser(usersInformtion);
        return ResponseEntity.status(HttpStatus.CREATED).body(usersInformtion1);
    }
}
