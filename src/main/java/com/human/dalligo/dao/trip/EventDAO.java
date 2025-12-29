package com.human.dalligo.dao.trip;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;

import com.human.dalligo.vo.trip.EventVO;


@Mapper
public interface EventDAO {
	
	// 전체 이벤트 조회
	List<EventVO> selectAll();
	// id로 단일 이벤트 조회
	EventVO selectOne(int id);

}
