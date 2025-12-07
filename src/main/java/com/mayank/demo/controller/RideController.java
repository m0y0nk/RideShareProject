package com.mayank.demo.controller;

import com.mayank.demo.dto.CreateRideRequest;
import com.mayank.demo.model.Ride;
import com.mayank.demo.service.JwtService;
import com.mayank.demo.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;
    private final JwtService jwtService;

    @PostMapping
    public Ride createRide(HttpServletRequest req, @RequestBody CreateRideRequest request) {
        String user = jwtService.extractClaims(req.getHeader("Authorization").substring(7)).getSubject();
        return rideService.createRide(user, request);
    }

    @PostMapping("/{id}/complete")
    public Ride complete(@PathVariable String id) {
        return rideService.completeRide(id);
    }
}

