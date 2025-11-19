package com.springsecurity.springsecurity.Service;

import com.springsecurity.springsecurity.Entity.UsersInformtion;
import com.springsecurity.springsecurity.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public UsersInformtion regiser(UsersInformtion usersInformtion){
        return userRepo.save(usersInformtion);
    }
}
