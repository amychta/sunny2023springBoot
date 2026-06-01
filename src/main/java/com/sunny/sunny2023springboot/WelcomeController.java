package com.sunny.sunny2023springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
            System.out.println(12345);
        System.out.println(12345);
        System.out.println(12345);
        System.out.println(12345);
        System.out.println(12345);
        return "You are welcome now " + ZonedDateTime.now(ZoneId.of("EST", ZoneId.SHORT_IDS));
    }

    public int plus(int a, int b) {
        return a + b;
    }
}
