package com.example.crudhw.student.application;

import com.example.crudhw.common.exception.BusinessException;
import com.example.crudhw.common.response.code.ErrorCode;
import com.example.crudhw.student.api.dto.request.StudentUpdateRequestDto;
import com.example.crudhw.student.domain.Student;
import com.example.crudhw.student.domain.repository.StudentRepository;
import com.example.crudhw.student.api.dto.request.StudentSaveRequestDto;
import com.example.crudhw.student.api.dto.response.StudentInfoResponseDto;
import com.example.crudhw.student.api.dto.response.StudentListResponseDto;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.BCException;
import org.aspectj.weaver.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {
    private final StudentRepository studentRepository;

    @Transactional
    public void studentSave(StudentSaveRequestDto studentSaveRequestDto) {
        Student student = Student.builder()
                .name(studentSaveRequestDto.name())
                .studentNumber(studentSaveRequestDto.studentNumber())
                .major(studentSaveRequestDto.major())
                .build();
        studentRepository.save(student);
    }

    public StudentInfoResponseDto studentFindOne(Long studentId) {
        Student student = studentRepository
                .findById(studentId)
                .orElseThrow(()->new BusinessException(
                        ErrorCode.STUDENT_NOT_FOUND_EXCEPTION,
                        ErrorCode.STUDENT_NOT_FOUND_EXCEPTION.getMessage() + studentId
                ));
        return StudentInfoResponseDto.from(student);
    }

    public Page<StudentInfoResponseDto> studentFindAll(Pageable pageable) {
        Page<Student> students = studentRepository.findAll(pageable);
        return students.map(StudentInfoResponseDto::from);
    }

    @Transactional
    public void studentUpdate(Long studentId,
                              StudentUpdateRequestDto studentUpdateRequestDto) {
        Student student = studentRepository.findById(studentId)
                        .orElseThrow(() -> new BusinessException(
                                ErrorCode.STUDENT_NOT_FOUND_EXCEPTION,
                                ErrorCode.STUDENT_NOT_FOUND_EXCEPTION.getMessage() + studentId
                        ));

        student.update(studentUpdateRequestDto);
    }

    @Transactional
    public void studentDelete(Long studentId) {
        Student student = studentRepository.findById(studentId)
                        .orElseThrow(() -> new BusinessException(
                                ErrorCode.STUDENT_NOT_FOUND_EXCEPTION,
                                ErrorCode.STUDENT_NOT_FOUND_EXCEPTION.getMessage() + studentId
                        ));

        studentRepository.delete(student);
    }
}
