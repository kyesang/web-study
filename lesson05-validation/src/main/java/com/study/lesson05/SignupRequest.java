package com.study.lesson05;

/**
 * 회원가입 요청.
 *
 * TODO 검증 어노테이션을 붙이세요. (jakarta.validation.constraints.*)
 *   - name  : 비어 있으면 안 됨      (@NotBlank)
 *   - email : 이메일 형식            (@Email, 그리고 비어 있으면 안 됨)
 *   - age   : 14 이상                (@Min)
 */
public record SignupRequest(String name, String email, int age) {
}
