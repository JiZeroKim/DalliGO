package com.human.dalligo.vo.community;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CommentVO {
	
	private int id;
	private int postId;
	private int userFk;
	private String userId;
	private String nickName;
	private String content;
	private LocalDateTime inDate;
}
