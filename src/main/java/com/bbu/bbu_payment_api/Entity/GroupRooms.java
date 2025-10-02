package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "GROUP_ROOM")
public class GroupRooms {

    @Id
    @Column(name = "group_room_id")
    private int groupRoomId;

    @Column(name = "group_id")
    private int groupId;

    @Column(name = "term_no")
    private int termNo;

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "start_payment")
    private LocalDateTime startPayment;
}