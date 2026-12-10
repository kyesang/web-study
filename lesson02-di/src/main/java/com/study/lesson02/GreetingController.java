package com.study.lesson02;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * TODO 1. @RestController 로 만드세요.
 * TODO 2. GreetingService 를 생성자 주입으로 받으세요.
 * TODO 3. GET /greetings/{name} -> greetAll(name) 결과를 JSON 배열로 응답
 */
@RestController
public class GreetingController {
    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService){
        this.greetingService = greetingService;
    }

    @GetMapping("/greetings/{name}")
    public List<String> greetings(@PathVariable String name){
        return greetingService.greetAll(name);
    }
}
