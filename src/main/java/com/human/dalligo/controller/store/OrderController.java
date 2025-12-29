package com.human.dalligo.controller.store;

import com.human.dalligo.service.store.OrderService;
import com.human.dalligo.vo.store.OrderVO;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // AJAX: 여러 상품 주문
    @PostMapping("/order")
    @ResponseBody
    public String order(@RequestBody List<OrderVO> orders) {
        try {
            orderService.placeOrders(orders);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }

    // 관리자 주문 조회
    @GetMapping("/store/admin/orderList")
    public String orderList(Model model) {
        List<OrderVO> orders = orderService.selectOrders();
        model.addAttribute("orders", orders);
        return "goodsshop/orderList"; // orderList.html 위치
    }
}