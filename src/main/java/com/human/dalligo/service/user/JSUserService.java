package com.human.dalligo.service.user;

import org.springframework.stereotype.Service;

import com.human.dalligo.dao.user.JSUserDAO;
import com.human.dalligo.vo.user.UserVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JSUserService {

	 private final JSUserDAO userDAO;

	    public void insert(UserVO user) {
	        userDAO.insert(user);
	    }

	    public UserVO login(String userId, String password) {
	        UserVO user = userDAO.getUserByUserId(userId);
	        if (user != null && user.getPassword().equals(password)) {
	            return user;
	        }
	        return null;
	    }

	    public UserVO getUserByUserId(String userId) {
	        return userDAO.getUserByUserId(userId);
	    }


	    public void updateUser(UserVO user) {
	        userDAO.updateUser(user);
	    }

	    public void deleteUser(String userId) {
	        userDAO.deleteUser(userId);
	    }
}
