package com.stu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stu.model.Stu;

public interface StuRepository extends JpaRepository<Stu, Long>{
	Stu findByEmailAndPassword(String email, String password);
}
