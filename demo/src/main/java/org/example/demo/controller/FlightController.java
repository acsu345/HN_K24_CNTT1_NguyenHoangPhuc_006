package org.example.demo.controller;

import org.example.demo.model.Flight;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/flight")
public class FlightController {
    List<Flight> flight = new ArrayList<>(
            List.of(
                    new Flight(1, "VJ-123", "Đà Nẵng", "2024-03-24 08:00", 2400000.0, "Ảnh logo"),
                    new Flight(2, "VN-456" , "Hà Nội", "2024-08-23 09:00" , 3500000.0, "Ảnh logo"),
                    new Flight(3, "BL-789" , "Tokyo", "2025-08-21 15:00" , 3200000.0 , "Ảnh logo")
            )
    );
    @GetMapping ("/list")
    public String list(){
        return "flight-list";
    }

    @PostMapping("/add")
    public String add(){
        return "flight-form";
    }

}
