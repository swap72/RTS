package com.example.RTS.Repository;

import com.example.RTS.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User,String> {



    User findUserByUsername(String username);
}
