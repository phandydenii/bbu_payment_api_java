package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "STUDENT_GROUP")
public class StudentGroups {

    @Id
    @Column(name = "STUDENT_GROUP_ID")
    private int studentGroupId;

    @Column(name = "STUDENT_ID")
    private String studentId;

    @Column(name = "TERM_NO")
    private int termNo;

    @Column(name = "GROUP_ID")
    private int groupId;
}