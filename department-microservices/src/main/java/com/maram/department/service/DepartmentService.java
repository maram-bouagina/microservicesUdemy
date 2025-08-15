package com.maram.department.service;

import com.maram.department.DTO.DepartmentDto;

public interface DepartmentService {
    DepartmentDto getDepartmentByCode(String code);
}