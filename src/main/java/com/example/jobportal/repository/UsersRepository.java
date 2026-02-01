package com.example.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jobportal.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Integer>{
	
	Optional<Users> findByEmail(String email);
}
