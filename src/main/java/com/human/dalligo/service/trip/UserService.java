package com.human.dalligo.service.trip;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.human.dalligo.dao.trip.UserDAO;
import com.human.dalligo.vo.user.UserVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserDAO userDAO;

    @Transactional(readOnly = true)
    public UserVO getUserByUserId(String userId) {
        return userDAO.selectUserByUserId(userId);
    }

    @Transactional(readOnly = true)
    public UserVO getUserById(int id) {
        return userDAO.selectUserById(id);
    }
}

