package com.maram.teacher.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import com.maram.teacher.entities.Teacher;

public interface TeacherRepository  extends JpaRepository<Teacher, Long> {

}