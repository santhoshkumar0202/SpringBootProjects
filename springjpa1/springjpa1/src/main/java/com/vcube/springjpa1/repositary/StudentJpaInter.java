package com.vcube.springjpa1.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.springjpa1.model.Student;

public interface StudentJpaInter  extends JpaRepository<Student, Integer>{

}
