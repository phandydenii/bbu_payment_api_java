package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "SCHOOL")
public class Schools {

    @Id
    @Column(name = "SCHOOL_ID")
    private int schoolId;

    @Column(name = "SCHOOL_NAME")
    private String schoolName;

    @Column(name = "SCHOOL_NAME_IN_KHMER")
    private String schoolNameInKhmer;

    @Column(name = "SCHOOL_CODE")
    private String schoolCode;

    @Column(name = "FACULTY_ID")
    private double facultyId;

    @Column(name = "IS_FOUNDATION_SCHOOL")
    private int isFoundationSchool;
}