package com.api.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api")
public class QuoteController {
    private final List<String> quotes = List.of(
            "The only way to do great work is to love what you do. - Steve Jobs",
            "Life is what happens when you're busy making other plans. - John Lennon",
            "Success is not in what you have, but who you are.",
            "Don't let yesterday take up too much of today.",
            "You miss 100% of the shots you don't take. - Wayne Gretzky"
    );
    private Random random = new Random();
    @GetMapping("/quote")
    public String getQuote() {
        int index = random.nextInt(quotes.size());
        return quotes.get(index);
    }
}
