package com.human.dalligo.controller.community;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.human.dalligo.service.community.ListService;
import com.human.dalligo.vo.community.ListVO;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/community")
public class ListController {

	private final ListService listservice;

	// 게시글 리스트
	@GetMapping(value = "/list", produces = "text/html")
	public String getList(@RequestParam(value = "category", required = false) String category,
						  @RequestParam(value = "search", required = false) String search, HttpServletRequest request,
						  Model model) {

		// 전체 게시글 조회
		List<ListVO> list = listservice.getListAll(category, search);
		model.addAttribute("list", list);		
		model.addAttribute("category", category);
		model.addAttribute("search", search);

		// Ajax 요청인지 판단
		boolean Ajax = "XMLHttpRequest".equals(request.getHeader("X-Requested-With"));

		if (Ajax) {
			return "/community/list :: postItems"; // fragment
		}

		return "/community/list"; // 최초 로딩용 전체 페이지
	}

	// 검색어 가져와서 List에 redirect
	@PostMapping("/search")
	public String getResultBySearch(@RequestParam("search") String search, RedirectAttributes redirect) {
		redirect.addAttribute("search", search); // URL 파라미터로 전달

		return "redirect:/community/list";
	}

}

