package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "FIELD")
public class Fields {

    @Id
    @Column(name = "FIELD_ID")
    private int fieldId;

    @Column(name = "FIELD_NAME")
    private String fieldName;

    @Column(name = "FIELD_NAME_IN_KHMER")
    private String fieldNameInKhmer;

    @Column(name = "SCHOOL_ID")
    private int schoolId;

    @Column(name = "DEGREE_ID")
    private Integer degreeId;

    @Column(name = "DEGREE_NAME")
    private String degreeName;

    @Column(name = "DEGREE_NAME_IN_KHMER")
    private String degreeNameInKhmer;
}
