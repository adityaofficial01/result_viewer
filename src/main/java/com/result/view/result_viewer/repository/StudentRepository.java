package com.result.view.result_viewer.repository;

import com.result.view.result_viewer.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
