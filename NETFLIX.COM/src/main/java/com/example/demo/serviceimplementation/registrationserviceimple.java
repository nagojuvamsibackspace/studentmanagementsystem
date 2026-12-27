 package com.example.demo.serviceimplementation;

import java.util.List;
import java.util.Optional;

import com.example.demo.repository.registrationrepository;
import com.example.demo.service.registrationservice;

public class registrationserviceimple implements registrationservice {
	final registrationrepository repo;

	registrationserviceimple(registrationrepository repo) {
		this.repo = repo;
	}

	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "sucessfully inserted";
	}

	@Override
	public String registrations(List<com.example.demo.models.registration> re) {
		repo.saveAll(re);
		return "sucessfully inserted";
	}

	@Override
	public String deleteById(Integer id) {
		repo.deleteById(id);
		return "sucessfully deleted:"+id;
	}

	@Override
	public String deleteByemail(String email) {
		repo.deleteByemail(email);
		return "sucessfully deleted:"+email;
	}

	@Override
	public String deleteBymobilenumber(long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "sucessfully deleted:"+mobilenumber;
	}

	@Override
	public String deleteByusername(String username) {
		repo.deleteByUsername(username);
		return "sucessfully deleted:"+username;
	}

	@Override
	public Optional<com.example.demo.models.registration> registrationdataByid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.registration registrationdataByemail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.registration registrationdataBymobilenumber(long mobilenumber) {
		return repo.findMobilenumber(mobilenumber);
	}

	@Override
	public com.example.demo.models.registration registrationdataByusername(String username) {
		return repo.findByUsername(username);
	}

	@Override
	public List<com.example.demo.models.registration> getalldetails() {
		return repo.findAll();
	}

}



