package com.booking.model;

public class Booking {
    private int userId;
    private String transport;
    private String departure;
    private String destination;
    private String date;

    public Booking(int userId, String transport, String departure, String destination, String date) {
        this.userId = userId;
        this.transport = transport;
        this.departure = departure;
        this.destination = destination;
        this.date = date;
    }

    public int getUserId() { return userId; }
    public String getTransport() { return transport; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public String getDate() { return date; }
}
