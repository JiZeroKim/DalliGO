package com.human.dalligo.dao.community;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;

import com.human.dalligo.vo.community.CommentVO;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CommentDAO {

	private final SqlSession sqlsession;
	
	private static String MAPPER = "com.human.dalligo.dao.community.CommentDAO";
	
	public void insertComment(CommentVO commentvo) {
		sqlsession.insert(MAPPER + ".insertComment", commentvo);
	}

	public List<CommentVO> getCommentsById(int postId) {
		
		List<CommentVO> commentList = sqlsession.selectList(MAPPER + ".selectCommentsById", postId);
		return commentList;
	}
	
	public CommentVO getOneCommentById(int id) {
		CommentVO insertedComment = sqlsession.selectOne(MAPPER + ".selectOneCommentById", id);
		return insertedComment;
	}

	public void updateComment(CommentVO commentvo) {
		sqlsession.update(MAPPER + ".updateComment", commentvo);
		
	}

	public void deleteComment(int id) {
		sqlsession.delete(MAPPER + ".deleteComment", id);
		
	}
}
