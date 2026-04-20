package org.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Flight {
    private long Id;
    @NotBlank(message = "Số hiệu chuyến bay không được để trống")
    @Size(min= 5, max = 20, message = "Phải nhiều hơn 5 hoặc bé hơn 20 ký tự")
    private String flightNumber;
    private String destination;
    private String departureTime;
    @Size(min = 100, max = 10000, message = "Giá vé không được để trống")
    private double ticketPrice;
    private String airlineLogo;

    public Flight(long id, String flightNumber, String destination, String departureTime, double ticketPrice, String airlineLogo) {
        Id = id;
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.ticketPrice = ticketPrice;
        this.airlineLogo = airlineLogo;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getAirlineLogo() {
        return airlineLogo;
    }

    public void setAirlineLogo(String airlineLogo) {
        this.airlineLogo = airlineLogo;
    }
}
