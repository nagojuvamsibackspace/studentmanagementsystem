package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.service.registrationservice;
@Controller
@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/ap1/v1")
public class registrationcontroller {
	final registrationservice service;

	registrationcontroller(registrationservice service) {
		this.service = service;
	}
	@PostMapping("/registration")
	public String registration(@RequestBody registration r) {
		return service.registration(r);
	}
	@PostMapping("/registrations")
	public String registrations(@RequestBody List<registration>re) {
		return service.registrations(re);
	}
	@DeleteMapping("/deleteregisterid/{id}")
	public String deleteByid(@PathVariable Integer id) {
		return service.deleteById(id);
	}
	@DeleteMapping("/deleteregisteremail/{email}")
	public String deleteByemail(@PathVariable String email) {
		return service.deleteByemail(email);
	}
	@DeleteMapping("/deleteregistermobilenumber/{mobilenumber}")
	public String deleteBymobilenumber(@PathVariable long mobilenumber) {
		return service.deleteBymobilenumber(mobilenumber);
	}
	@DeleteMapping("/deleteregisterusername/{username}")
	public String deleteByusername(@PathVariable String username) {
		return service.deleteByusername(username);
	}
	@GetMapping("/registerid/{id}")
	public Optional<registration> registrationdatabyid(@PathVariable Integer id){
		return service.registrationdataByid(id);
	}
	@GetMapping("/registeremail/{email}")
	public registration registrationdatabyemail(@PathVariable String email) {
		return service.registrationdataByemail(email);
	}
	@GetMapping("/registermobilenumber/{mobilenumber}")
	public registration registrationdatabymobilenumber(@PathVariable long mobilenumber) {
		return service.registrationdataBymobilenumber(mobilenumber);
	}
	@GetMapping("/registerusername/{username}")
	public registration registrationdatabyusername(@PathVariable String username) {
		return service.registrationdataByusername(username);
	}
	@GetMapping("/registrationsdata")
	public List<registration>getalldetails(){
		return service.getalldetails();
	}
	

	

}