package com.study.lesson04;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TODO 1. GET /info     -> {"name":"web-study","maxItems":5}  (StudyProperties 를 주입받아 사용)
 * TODO 2. GET /greeting -> 설정 study.greeting 의 값. 없으면 "안녕하세요" (@Value + 기본값 문법 ${키:기본값})
 */
@RestController
public class InfoController {
    private final StudyProperties studyProperties;
    private final String greeting;

    
    public InfoController(StudyProperties studyProperties, @Value("${study.greeting:안녕하세요}") String greeting){
        this.studyProperties = studyProperties;
        this.greeting = greeting;
    }

    @GetMapping("/info")
    public StudyProperties info(){
        return this.studyProperties;
    }
    
    @GetMapping("/greeting")
    public String greeting(){
        return greeting;
    }
}
