package com.maram.teacher.service;



import com.maram.teacher.DTO.APIResponseDto;
import com.maram.teacher.DTO.TeacherDto;

public interface TeacherService {
    APIResponseDto getTeacherById(Long id);
}