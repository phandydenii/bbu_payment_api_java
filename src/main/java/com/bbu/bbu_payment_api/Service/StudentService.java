package com.bbu.bbu_payment_api.Service;

import com.bbu.bbu_payment_api.Configure.CampusRoutingDataSource;
import com.bbu.bbu_payment_api.Entity.Students;
import com.bbu.bbu_payment_api.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentService;

    public StudentService(StudentRepository studentService) {
        this.studentService = studentService;
    }

    public Optional<Students> getStudent(String studentId) {
        CampusRoutingDataSource.setCampusKey(studentId.toLowerCase().substring(
                0,
                2
        ));
        var data = studentService.findByStudentId(studentId);
        CampusRoutingDataSource.clear();
        return data;
    }

    public Students save(Students students) {
        return studentService.save(students);
    }
}
