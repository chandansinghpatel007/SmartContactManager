package com.csp.scm.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.csp.scm.entities.User;

public interface UserRepository extends JpaRepository<User,Integer>{

    //Finder Method
    Optional<User> findByEmail(String email);
}
