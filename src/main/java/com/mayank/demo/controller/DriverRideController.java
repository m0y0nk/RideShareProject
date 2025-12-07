package com.mayank.demo.controller;

import com.mayank.demo.model.Ride;
import com.mayank.demo.repository.RideRepository;
import com.mayank.demo.service.JwtService;
import com.mayank.demo.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/v1/driver/rides")
@RequiredArgsConstructor
public class DriverRideController {

    private final RideRepository rideRepository;
    private final RideService rideService;
    private final JwtService jwtService;

    @GetMapping("/requests")
    public List<Ride> pendingRequests() {
        return rideRepository.findByStatus("REQUESTED");
    }

    @PostMapping("/{id}/accept")
    public Ride accept(@PathVariable String id, HttpServletRequest req) {
        String driver = jwtService.extractClaims(req.getHeader("Authorization").substring(7)).getSubject();
        return rideService.acceptRide(id, driver);
    }
}

