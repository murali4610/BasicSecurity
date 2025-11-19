package com.springsecurity.springsecurity.Repository;

import com.springsecurity.springsecurity.Entity.UsersInformtion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UsersInformtion,Integer> {
  UsersInformtion findByUserName(String userName);
}
