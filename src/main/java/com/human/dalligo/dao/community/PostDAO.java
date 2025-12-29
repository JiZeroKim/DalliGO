package com.human.dalligo.dao.community;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.human.dalligo.vo.community.FileVO;
import com.human.dalligo.vo.community.PostVO;

@Repository
public class PostDAO {

	@Autowired
	SqlSession sqlsession;
	
	private static String MAPPER = "com.human.dalligo.dao.community.PostDAO";
	
	public void insert(PostVO postvo) {
		sqlsession.insert(MAPPER + ".insert", postvo);
	}
	
	public PostVO getDetailByPostId(int postId) {
		PostVO detailvo = sqlsession.selectOne(MAPPER + ".selectOneByPostId", postId);
		return detailvo;
	}


	public void insertFiles(FileVO filevo) {
		sqlsession.insert(MAPPER + ".insertFiles", filevo);
		
	}
}