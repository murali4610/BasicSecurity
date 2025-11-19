package com.springsecurity.springsecurity.Service;

import com.springsecurity.springsecurity.Entity.UserPrincilpe;
import com.springsecurity.springsecurity.Entity.UsersInformtion;
import com.springsecurity.springsecurity.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailesService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsersInformtion usersInformtion =userRepo.findByUserName(username);
        if(usersInformtion ==null){
            System.out.println("user not found");
            throw new UsernameNotFoundException("user not found");
        }
        return new MyUserDetails(usersInformtion);
    }

}
