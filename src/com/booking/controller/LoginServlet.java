package com.booking.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.booking.dao.UserDAO;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO userDAO = new UserDAO();

        // Debugging: Print received username and password
        System.out.println("Login attempt for username: " + username);

        // Check if the user exists
        int userId = userDAO.getUserId(username, password);

        if (userId == -1) {
            // User does not exist, register the user automatically
            System.out.println("User not found. Registering new user...");
            boolean isRegistered = userDAO.addUser(username, password);
            if (isRegistered) {
                userId = userDAO.getUserId(username, password);
                System.out.println("User registered successfully with ID: " + userId);
            } else {
                response.getWriter().println("User registration failed!");
                return;
            }
        }

        // Check if login is successful
        if (userId != -1) {
            // Create session for the user
            HttpSession session = request.getSession();
            session.setAttribute("userId", userId);

            // Debugging: Print successful login
            System.out.println("Login successful. Redirecting to booking page...");

            // Redirect to booking.jsp
            response.sendRedirect("booking.jsp");
        } else {
            // Debugging: Invalid login attempt
            System.out.println("Invalid username or password.");

            // Invalid login
            response.getWriter().println("Invalid username/password!");
        }
    }
}

