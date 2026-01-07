package com.jspider.jdbc_and_servlet_api_crud_operation_ui.controller;

import java.io.IOException;

import com.jspider.jdbc_and_servlet_api_crud_operation_dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation_dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/userEdit")

public class UpdateUserController extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		long phone = Long.parseLong(req.getParameter("phone"));

		User user = new User();
		user.setId(id);
		user.setName(name);
		user.setEmail(email);
		user.setPassword(password);
		user.setPhone(phone);

		UserDao userDao = new UserDao();
		
		User user2=userDao.updateUserDao(user);
		
		if(user2!=null) {

			req.getRequestDispatcher("display.jsp").forward(req, resp);
		}
	}

}
