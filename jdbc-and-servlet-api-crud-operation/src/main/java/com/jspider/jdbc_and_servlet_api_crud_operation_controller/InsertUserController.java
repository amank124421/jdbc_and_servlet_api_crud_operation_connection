package com.jspider.jdbc_and_servlet_api_crud_operation_controller;

import com.jspider.jdbc_and_servlet_api_crud_operation_dao.UserDao;
import com.jspider.jdbc_and_servlet_api_crud_operation_dto.User;

public class InsertUserController {
    
    public static void main(String[] args) {
        System.out.println("Main method executing...");

        UserDao dao = new UserDao();

        // Create new user object
        User user = new User();
        user.setId(1235);
        user.setName("abcd");
        user.setEmail("abcd@gmail.com");
        user.setPassword("1234567@abc");
        user.setPhone(5678667L); // long literal

        // Save user and check if it was successful
        User savedUser = dao.saveUserDao(user);

        if (savedUser != null) {
            System.out.println("✅ Data saved successfully!");
        } else {
            System.out.println("❌ Something went wrong while saving data.");
        }
    }
}
