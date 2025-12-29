package com.human.dalligo.dao.community;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.human.dalligo.vo.community.ListVO;
import com.human.dalligo.vo.community.PostVO;

@Repository
public class ListDAO {

    @Autowired
    private SqlSession sqlSession;

    private static final String MAPPER = "com.human.dalligo.dao.community.ListDAO";

    // 전체 조회
    public List<ListVO> getListAll(String category, String search) {
        return sqlSession.selectList(MAPPER + ".selectAll");
    }
    
    // 단건 조회
    public PostVO getListById(int id) {
        return sqlSession.selectOne(MAPPER + ".selectOneById", id);
    }
    
    // 카테고리별 조회
	public List<ListVO> getListByCategory(String category) {
		return sqlSession.selectList(MAPPER + ".selectAllByCategory", category);
	}
	
	// 검색어 조회
	public List<ListVO> getListBySearch(String search) {
		return sqlSession.selectList(MAPPER + ".selectAllBySearch", search);
	}
}