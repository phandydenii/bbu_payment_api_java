package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "STAGE")
public class Stages {

    @Id
    @Column(name = "STAGE_ID")
    private int stageId;

    @Column(name = "PROMOTION_ID")
    private int promotionId;

    @Column(name = "STAGE_NO")
    private int stageNo;

    @Column(name = "STATUS")
    private String status;
}