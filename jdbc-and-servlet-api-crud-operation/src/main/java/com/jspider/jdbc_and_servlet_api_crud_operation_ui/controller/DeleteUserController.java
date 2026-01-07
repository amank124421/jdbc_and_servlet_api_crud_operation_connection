package com.jspider.jdbc_and_servlet_api_crud_operation_ui.controller;

import java.io.IOException;

import com.jspider.jdbc_and_servlet_api_crud_operation_dao.UserDao;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(value = "/delete")

public class DeleteUserController extends GenericServlet{
	
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		int id=Integer.parseInt(req.getParameter("id"));
		
		
		UserDao userDao = new UserDao();
		
		boolean b=userDao.deleteUserByIdDao(id);
		
		if(b) {
			
			System.out.println("delete user id is = "+id);
			
			req.getRequestDispatcher("display.jsp").forward(req, res);
			
		}
		
		
		
	}

}
