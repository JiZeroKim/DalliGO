package com.human.dalligo.service.store;

import com.human.dalligo.dao.store.GoodsDAO;
import com.human.dalligo.dao.store.OrderDAO;
import com.human.dalligo.vo.store.OrderVO;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderDAO orderDAO;
    private final GoodsDAO goodsDAO;

    // 여러 주문 처리
    public void placeOrders(List<OrderVO> orderList) {
        for(OrderVO vo : orderList) {
            orderDAO.insertOrder(vo);
            goodsDAO.decreaseStock(vo.getGoodsId(), vo.getQuantity());
        }
    }

    public List<OrderVO> selectOrders() {
        return orderDAO.selectOrders();
    }
}