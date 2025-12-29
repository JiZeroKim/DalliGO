package com.human.dalligo.controller.trip;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.human.dalligo.service.trip.EventService;
import com.human.dalligo.service.trip.TripService;
import com.human.dalligo.vo.trip.EventVO;
import com.human.dalligo.vo.trip.TripVO;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class EventController {

	private final EventService eventService;
	private final TripService tripService;

// 전체 이벤트 목록 페이지
	@GetMapping({ "/events" })
	public String rootToEvents(Model model, HttpSession session) {
		// List<LshEventVO> list = eventService.getAllEvents();
		model.addAttribute("events", eventService.getAllEvents());
		model.addAttribute("isLogin", session.getAttribute("loginUser") != null);
		return "event/list"; // event/list.html
	}

// 이벤트 상세 페이지
	@GetMapping("/events/{id}")
	public String eventDetail(@PathVariable int id, Model model) {

		EventVO ev = eventService.getEvent(id);
		if (ev == null)
			return "error";
		model.addAttribute("event", ev);
		// trips for the event (may be empty)
		List<TripVO> trips = tripService.getTripsByEvent(id);
		model.addAttribute("trips", trips);
		return "event/detail";
	}
}
