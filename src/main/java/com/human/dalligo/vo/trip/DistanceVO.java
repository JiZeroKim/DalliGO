package com.human.dalligo.vo.trip;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DistanceVO {
    private int id;
    private String startCity;
    private String endCity;
    private BigDecimal distance;
}

