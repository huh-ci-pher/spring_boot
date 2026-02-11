package com.demo.spring_boot_demo.repository;

import com.demo.spring_boot_demo.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByNameIgnoreCaseAndEmailIgnoreCase(String name, String email);
}
