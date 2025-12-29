package com.human.dalligo.service.trip;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.human.dalligo.dao.trip.DistanceDAO;
import com.human.dalligo.vo.trip.DistanceVO;

@Service
@RequiredArgsConstructor
public class DistanceService {

    private final DistanceDAO distanceDAO;

    public Integer getDistance(String startCity, String endCity) {

        // 1) 동일 도시면 0km
        if (startCity.equals(endCity)) {
            return 0;
        }

        // 2) DB 조회
        DistanceVO vo = distanceDAO.selectDistance(startCity, endCity);

        // 3) 값이 없으면 0km
        if (vo == null || vo.getDistance() == null) {
            return 0;
        }

        // 4) BigDecimal → int 변환
        return vo.getDistance().intValue();
    }

}

