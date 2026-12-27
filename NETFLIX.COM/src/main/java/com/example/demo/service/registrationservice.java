package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;

public interface registrationservice {
	public String registration(registration r);
	public String registrations(List<registration>re);
	public String deleteById(Integer id);
	public String deleteByemail(String email);
	public String deleteBymobilenumber(long mobilenumber);
	public String deleteByusername(String username);
	public Optional<registration> registrationdataByid(Integer id);
	public registration registrationdataByemail(String email);
	public registration registrationdataBymobilenumber(long mobilenumber);
	public registration registrationdataByusername(String username);
	public List<registration>getalldetails();
	
}