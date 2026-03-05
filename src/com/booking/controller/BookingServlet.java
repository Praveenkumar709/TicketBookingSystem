package com.booking.controller;

import com.booking.dao.BookingDAO;
import com.booking.model.Booking;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class BookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String transportType = request.getParameter("transportType");
        String departure = request.getParameter("departure");
        String destination = request.getParameter("destination");
        String travelDate = request.getParameter("travelDate");

        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");

        Booking booking = new Booking(userId, transportType, departure, destination, travelDate);
        BookingDAO bookingDAO = new BookingDAO();

        if (bookingDAO.saveBooking(booking)) {
    RequestDispatcher rd = request.getRequestDispatcher("success.jsp");
    rd.forward(request, response);
} else {
    RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
    rd.forward(request, response);
}

    }
}
