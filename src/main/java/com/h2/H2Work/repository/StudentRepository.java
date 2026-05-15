package com.h2.H2Work.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.h2.H2Work.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
