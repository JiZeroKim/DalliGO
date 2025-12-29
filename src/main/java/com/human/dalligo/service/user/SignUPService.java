package com.human.dalligo.service.user;

import org.springframework.stereotype.Service;

import com.human.dalligo.dao.user.JSUserDAO;
import com.human.dalligo.vo.user.UserVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SignUPService {

    private final JSUserDAO userDAO;

    // 회원가입
    public void insert(UserVO uservo) {
        userDAO.insert(uservo);
    }


}
