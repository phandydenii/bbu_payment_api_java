package com.bbu.bbu_payment_api.Repository;

import com.bbu.bbu_payment_api.Entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Students, String> {
    Optional<Students> findByStudentId(String studentId);
}
