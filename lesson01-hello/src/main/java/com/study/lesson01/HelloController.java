package com.study.lesson01;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * TODO 1. GET /hello          -> "Hello, Spring Boot!"
 * TODO 2. GET /hello/{name}   -> "Hello, {name}!"
 *
 * 힌트: @GetMapping, @PathVariable
 */
@RestController
public class HelloController {
    
    @GetMapping("/hello")
    public String hello(){
        return "Hello, Spring Boot!";
    }

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name){
        return "Hello, " + name + "!";
    }

    // `GET /time` 을 만들어 현재 시각(`LocalDateTime.now()`)을 문자열로 응답해 보세요.
    @GetMapping("/time")
    public String time(){
        return LocalDateTime.now().toString();
    }
}
