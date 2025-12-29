package com.human.dalligo.service.trip;

import java.util.List;

import org.springframework.stereotype.Service;

import com.human.dalligo.dao.trip.EventDAO;
import com.human.dalligo.vo.trip.EventVO;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class EventService {

	private final EventDAO eventDAO;

	public List<EventVO> getAllEvents() {
		return eventDAO.selectAll();
	}

	public EventVO getEvent(int id) {
		return eventDAO.selectOne(id);
	}

//	public int addEvent(LshEventVO vo) {
//		return eventDAO.insert(vo);
//	}
}

