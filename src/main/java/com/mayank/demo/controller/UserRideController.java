package com.mayank.demo.controller;

import com.mayank.demo.model.Ride;
import com.mayank.demo.service.JwtService;
import com.mayank.demo.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserRideController {

    private final RideService rideService;
    private final JwtService jwtService;

    @GetMapping("/rides")
    public List<Ride> myRides(HttpServletRequest req) {
        String auth = req.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing Authorization header");
        }
        String token = auth.substring(7);
        String username = jwtService.extractClaims(token).getSubject();
        return rideService.getUserRides(username);
    }
}
