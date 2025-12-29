package com.human.dalligo.dao.community;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;

import com.human.dalligo.vo.community.CommentVO;
import com.human.dalligo.vo.community.DetailVO;
import com.human.dalligo.vo.community.FileVO;
import com.human.dalligo.vo.community.LikeVO;
import com.human.dalligo.vo.community.PostVO;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class DetailDAO {
	
	private final SqlSession sqlsession;
	
	private static String MAPPER = "com.human.dalligo.dao.community.DetailDAO";


	public DetailVO detailById(int id) {
		DetailVO detail = sqlsession.selectOne(MAPPER + ".selectDetailById", id);
		return detail;
	}
	
	public void update(PostVO postvo) {
		sqlsession.update(MAPPER + ".update", postvo);
	}
	
	public void delete(Integer id) {
		sqlsession.delete(MAPPER + ".deleteById", id);		
	}

	public List<FileVO> getFiles(int id) {
		List<FileVO> list = sqlsession.selectList(MAPPER + ".selectFilesById", id);
		return list;
	}

	public String getNicknameByUserId(int userId) {
		String nickName = sqlsession.selectOne(MAPPER + ".selectNicknameByUserId", userId);
		return nickName;
	}

	
	public List<FileVO> findFilesByPostId(int postId) {
		List<FileVO> oldFileList = sqlsession.selectList(MAPPER + ".selectFilesByPostId", postId);
		return oldFileList;
	}

	public void deleteFilesByPostId(int postId) {
		sqlsession.delete(MAPPER + ".deleteFilesByPostId", postId);
		
	}
}
