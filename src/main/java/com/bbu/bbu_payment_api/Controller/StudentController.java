package com.bbu.bbu_payment_api.Controller;

import com.bbu.bbu_payment_api.Configure.ApiResponse;
import com.bbu.bbu_payment_api.Service.JsonService;
import com.bbu.bbu_payment_api.Service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/bbu/app-pay/v1/student")
@Tag(name = "Students", description = "Students API endpoints")
public class StudentController {
    private final StudentService studentService;
    private final JsonService jsonService;

    public StudentController(StudentService studentService, JsonService jsonService) {
        this.studentService = studentService;
        this.jsonService = jsonService;
    }


    @GetMapping("/{studentId}")
    @Operation(summary = "Get student by ID")
    public ResponseEntity<?> getStudent(@PathVariable String studentId) {
        try {
            // Find the student by ID.
            // The service method should return an Optional<Students> to handle cases where the student is not found.
            var studentOptional = studentService.getStudent(studentId);

            if (studentOptional.isPresent()) {
                var student = studentOptional.get();
                // Return a success response with the student data.
                return ResponseEntity.ok(new ApiResponse(
                        student,
                        "200",
                        "Successfully retrieved student."
                ));
            } else {
                // If the student isn't found, return a 404 Not Found status.
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse(
                        null,
                        "404",
                        "Students not found."
                ));
            }
        } catch (Exception e) {
            // Return an internal server error response.
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(
                    null,
                    "500",
                    "An internal server error occurred."
            ));
        }
    }

//    @PostMapping()
//    @Operation(summary = "Create new students")
//    public ResponseEntity<?> createStudent(@RequestBody Students students) {
//        try {
//            if (students == null) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(
//                        null,
//                        "400",
//                        "Students cannot be null."
//                ));
//
//            }
//            var studentOptional = studentService.getStudent(students.getStudentId());
//            if (studentOptional.isPresent()) {
//                return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse(
//                        null,
//                        "409",
//                        "Students already exists."
//                ));
//            }
//            var newStudent = studentService.save(students);
//            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse(
//                    newStudent,
//                    "200",
//                    "Successfully created students."
//            ));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(
//                    null,
//                    "500",
//                    "An internal server error occurred." + e.getMessage()
//            ));
//        }
//    }

//    @GetMapping("/users")
//    public Object getAllUsers() throws IOException {
//        return jsonService.getUserFromJson();
//    }
}
