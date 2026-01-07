package com.jspider.jdbc_and_servlet_api_crud_operation_controller;

import java.util.List;

import com.jspider.jdbc_and_servlet_api_crud_operation_dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation_dto.User;

public class DisplayAllUserController {
	
	     public static void main(String args[]) {
	    	 UserDao userDao=new UserDao();
	    	 userDao.getAllUserDao();
	    	 
	    	 List<User>users=userDao.getAllUserDao();
	    	 
	    	 if(!users.isEmpty()) {
	    		 for (User user : users) {
					System.out.println(user);
				}
	    	 }
	    	 else {
	    		 System.out.println("no data preset");
	    	 }
	    	 
	     }
}

