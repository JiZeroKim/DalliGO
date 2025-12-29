package com.human.dalligo.dao.community;

import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;

import com.human.dalligo.vo.community.LikeVO;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class LikeDAO {

	private final SqlSession sqlsession;
	
	private static String MAPPER = "com.human.dalligo.dao.community.LikeDAO";
	
	// post_likes에 user_id기반 좋아요가 있는지 검사
	public int isLiked(LikeVO likevo) {
		int liked = sqlsession.selectOne(MAPPER + ".isLikedByUserId", likevo);
		return liked;
	}
	
	// post_likes에 user_id기반 좋아요 insert
	public void insertLike(LikeVO likevo) {
		sqlsession.insert(MAPPER + ".insertLike", likevo);
	}
	
	// post_likes에 user_id기반 좋아요 delete
	public void deleteLike(LikeVO likevo) {
		sqlsession.delete(MAPPER + ".deleteLike", likevo);
		
	}

	public int countLikes(int postId) {
		int countLikes = sqlsession.selectOne(MAPPER + ".selectCountLikes", postId);
		return countLikes;
	}
}
