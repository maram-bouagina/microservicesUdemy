package com.maram.department.repos;

import com.maram.department.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository  extends JpaRepository<Department,Long>{
    Department findByDepCode(String code);
}