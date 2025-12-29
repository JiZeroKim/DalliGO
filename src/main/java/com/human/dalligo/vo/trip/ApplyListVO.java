package com.human.dalligo.vo.trip;

import java.sql.Timestamp;

import com.human.dalligo.service.trip.TripService;

import lombok.Data;

@Data
public class ApplyListVO {

    private int applyId;
    private String userId;
    private String startCity;
    private String endCity;
    private String title;
    private Timestamp date;
    private int applyCount;
    private String status;

}
