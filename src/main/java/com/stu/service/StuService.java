package com.stu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stu.model.Stu;
import com.stu.repository.StuRepository;

@Service
public class StuService {
	
	@Autowired
	private StuRepository repo;
	
	public void register(Stu e) {
		repo.save(e);
	}
	
	public Stu login(String email, String password) {
		return repo.findByEmailAndPassword(email, password);
	}
}
