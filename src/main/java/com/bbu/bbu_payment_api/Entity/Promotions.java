package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "PROMOTION")
public class Promotions {

    @Id
    @Column(name = "PROMOTION_ID")
    private int promotionId;

    @Column(name = "DEGREE_ID")
    private int degreeId;

    @Column(name = "SCHOOL_ID")
    private int schoolId;

    @Column(name = "PROMOTION_NO")
    private int promotionNo;

    @Column(name = "ACADEMIC_YEAR_START")
    private int academicYearStart;

    @Column(name = "ACADEMIC_YEAR_END")
    private int academicYearEnd;

    @Column(name = "STATUS")
    private String status;
}