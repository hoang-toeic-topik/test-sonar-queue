package com.example.spring_sonar_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("/api")
public class RandomNumberController {

    private final Random random = new Random();

    @GetMapping("/random")
    public RandomNumberResponse getRandomNumber() {
        int randomNumber = random.nextInt(100);
        return new RandomNumberResponse(randomNumber);
    }

    public record RandomNumberResponse(int value) {}
}

