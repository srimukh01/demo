package com.example.demorender;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users,Integer> {
  Users findByEmail(String email);

  List<Users> findAll();

}