package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "[GROUP]")
@Data                       // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor          // generates a no-args constructor
@AllArgsConstructor         // generates a constructor with all fields
@Builder                    // enables builder pattern
public class Groups {

    @Id
    @Column(name = "GROUP_ID")
    private int groupId;

    @Column(name = "GROUP_NAME")
    private String groupName;

    @Column(name = "STUDY_TIME")
    private String studyTime;

    @Column(name = "STAGE_ID")
    private int stageId;

    @Column(name = "FIELD_ID")
    private int fieldId;

    @Column(name = "CREATED_IN_TERM_NO")
    private int createdInTermNo;

    @Column(name = "NOTE")
    private String note;
}
