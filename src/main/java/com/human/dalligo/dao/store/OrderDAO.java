package com.human.dalligo.dao.store;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.human.dalligo.vo.store.OrderVO;

@Repository
public class OrderDAO {

    @Autowired
    private SqlSession sqlSession;

    private static final String MAPPER = "com.human.dalligo.dao.store.OrderDAO";

    public void insertOrder(OrderVO vo) {
        sqlSession.insert(MAPPER + ".insertOrder", vo);
    }

    public List<OrderVO> selectOrders() {
        return sqlSession.selectList(MAPPER + ".selectOrders");
    }
}