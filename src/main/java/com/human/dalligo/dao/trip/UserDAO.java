package com.human.dalligo.dao.trip;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.human.dalligo.vo.user.UserVO;

@Mapper
public interface UserDAO {

    // userId로 단일 유저 조회
    UserVO selectUserByUserId(@Param("userId") String userId);

    // 필요하면 ID로도 조회 가능
    UserVO selectUserById(@Param("id") int id);
}

