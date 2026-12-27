package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.registration;

public interface registrationrepository extends JpaRepository<registration, Integer>{
	void deleteByemail(String email);
	void deleteByUsername(String username);
	void deleteByMobilenumber(long mobilenumber);
	registration findByEmail(String email);
	registration findMobilenumber(long mobilenumber);
	registration findByUsername(String username);
	
	
	

}
