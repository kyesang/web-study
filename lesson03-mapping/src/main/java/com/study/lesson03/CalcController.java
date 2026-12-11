package com.study.lesson03;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 요청/응답 다루기 연습. 기본 경로는 /calc 입니다. (@RequestMapping("/calc") 활용)
 *
 * TODO 1. GET  /calc/add?a=1&b=2            -> 본문 "3"                   (@RequestParam)
 * TODO 2. GET  /calc/power?base=2&exp=3     -> 본문 "8"
 *                                              exp 를 생략하면 기본값 2    (defaultValue)
 * TODO 3. POST /calc/multiply  {"a":3,"b":4} -> {"result":12}             (@RequestBody, 레코드 응답)
 * TODO 4. GET  /calc/divide?a=10&b=2        -> {"result":5}
 *                                              b 가 0 이면 400 Bad Request (ResponseEntity)
 * TODO 5. GET  /calc/hello  (요청 헤더 X-Name: Kim) -> 본문 "Hi, Kim"      (@RequestHeader)
 */
@RestController
@RequestMapping("/calc")
public class CalcController {
    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b){
        return a+b;
    }

    @GetMapping("/power")
    public int power(@RequestParam int base, @RequestParam(defaultValue ="2") int exp){
        return (int) Math.pow(base, exp);
    }

    @PostMapping("/multiply")
    public ResultResponse multiply(@RequestBody MultiplyRequest req){
        return new ResultResponse(req.a() * req.b());
    }

    @GetMapping("/divide")
    public ResponseEntity<ResultResponse> divide(@RequestParam int a, @RequestParam int b){
        if (b==0) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(new ResultResponse(a/b));
    }

    @GetMapping("/hello")
    public String hello(@RequestHeader("X-Name") String name){
        return "Hi, " + name;
    }
}
