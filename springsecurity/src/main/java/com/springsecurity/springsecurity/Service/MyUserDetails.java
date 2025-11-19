package com.springsecurity.springsecurity.Service;

import com.springsecurity.springsecurity.Entity.UsersInformtion;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public class MyUserDetails implements UserDetails {

    private UsersInformtion userInformation;

    public MyUserDetails(UsersInformtion userInformation) {
        this.userInformation = userInformation;
    }

    @Override
    public List<SimpleGrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("USER")); // default role
    }

    @Override
    public String getPassword() {
        return userInformation.getPassword();
    }

    @Override
    public String getUsername() {
        return userInformation.getUserName();
    }
}
