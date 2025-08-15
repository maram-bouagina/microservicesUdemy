package com.maram.teacher.service;



import com.maram.teacher.DTO.APIResponseDto;
import com.maram.teacher.DTO.DepartmentDto;
import com.maram.teacher.DTO.TeacherDto;
import com.maram.teacher.entities.Teacher;
import com.maram.teacher.repositories.TeacherRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class TeacherServiceImpl implements TeacherService {

    private TeacherRepository teacherRepository;
    private WebClient webClient;
    @Override
    public APIResponseDto getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id).get();

        DepartmentDto departmentDto = webClient.get()
                .uri("http://localhost:8081/api/departments/" +
                        teacher.getDepCode())
                .retrieve()
                .bodyToMono(DepartmentDto.class)
                .block();

        TeacherDto teacherDto= new TeacherDto(
                teacher.getId(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getDepCode()
        );
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setTeacherDto(teacherDto);
        apiResponseDto.setDepartmentDto(departmentDto);

        return apiResponseDto;
    }
}