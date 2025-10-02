package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "TERM")
public class Terms {

    @Id
    @Column(name = "TERM_ID")
    private int termId;

    @Column(name = "STAGE_ID")
    private int stageId;

    @Column(name = "TERM_NO")
    private int termNo;

    @Column(name = "START_DATE")
    private Date startDate;

    @Column(name = "END_DATE")
    private Date endDate;

    @Column(name = "ACADEMIC_YEAR_START")
    private int academicYearStart;

    @Column(name = "ACADEMIC_YEAR_END")
    private int academicYearEnd;

    @Column(name = "STATUS")
    private String status;
}
