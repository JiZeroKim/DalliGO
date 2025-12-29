package com.human.dalligo.dao.trip;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.human.dalligo.vo.trip.DistanceVO;

@Mapper
public interface DistanceDAO {

    DistanceVO selectDistance(
        @Param("startCity") String startCity,
        @Param("endCity") String endCity
    );
}

