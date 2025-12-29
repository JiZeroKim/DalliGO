package com.human.dalligo.vo.community;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LikeVO {
	private int id;
	private int postId;
	private String userId;
	private LocalDateTime inDate;
	
}
