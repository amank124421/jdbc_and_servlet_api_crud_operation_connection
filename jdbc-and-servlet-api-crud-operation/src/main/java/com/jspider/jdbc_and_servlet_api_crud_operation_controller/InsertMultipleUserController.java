package com.jspider.jdbc_and_servlet_api_crud_operation_controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jspider.jdbc_and_servlet_api_crud_operation_connection.JdbcConnection;
import com.jspider.jdbc_and_servlet_api_crud_operation_dto.User;

public class InsertMultipleUserController {

	public static void main(String[] args) {

		Connection connection = JdbcConnection.getJdbcConnection();

		User user1 = new User();

		user1.setId(9999);
		user1.setName("abc");
		user1.setEmail("abc999@gmail.com");
		user1.setPassword("123456@abc");
		user1.setPhone(9999999);

		User user2 = new User();

		user2.setId(10000);
		user2.setName("abc");
		user2.setEmail("abc1000@gmail.com");
		user2.setPassword("123456@abc");
		user2.setPhone(10000000);

		User user3 = new User();

		user3.setId(101010);
		user3.setName("abc");
		user3.setEmail("abc101010@gmail.com");
		user3.setPassword("123456@abc");
		user3.setPhone(10101010);

		String insertUserQuery = "insert into user(id,name,email,password,phone) values(?,?,?,?,?)";

		try {
			PreparedStatement ps = connection.prepareStatement(insertUserQuery);
			
			ps.setInt(1, user1.getId());
			ps.setString(2, user1.getName());
			ps.setString(3, user1.getEmail());
			ps.setString(4, user1.getPassword());
			ps.setLong(5, user1.getPhone());
			ps.addBatch();
			
			ps.setInt(1, user2.getId());
			ps.setString(2, user2.getName());
			ps.setString(3, user2.getEmail());
			ps.setString(4, user2.getPassword());
			ps.setLong(5, user2.getPhone());
			ps.addBatch();
			
			ps.setInt(1, user3.getId());
			ps.setString(2, user3.getName());
			ps.setString(3, user3.getEmail());
			ps.setString(4, user3.getPassword());
			ps.setLong(5, user3.getPhone());
			ps.addBatch();
			
			int a[]=ps.executeBatch();
			
			System.out.println(a.length);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
