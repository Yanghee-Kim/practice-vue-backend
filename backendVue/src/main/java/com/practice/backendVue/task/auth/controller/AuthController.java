package com.practice.backendVue.task.auth.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.backendVue.task.auth.service.AuthService;

import lombok.RequiredArgsConstructor;

/**
 * 
 * AuthController
 *
 * @author  김양희
 * @since   2026. 2. 12.
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 * 수정일         수정자        수정내용
 * ----------   --------    ---------------------------
 * 2026. 2. 12.   김양희       최초 생성
 *
 * </pre>
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;
	
	@PostMapping("/login")
	public Map<String, Object> login(@RequestBody Map<String, Object> params){
        String loginId = (String) params.get("login_id");
        String loginPw = (String) params.get("login_pw");

        if (loginId == null || loginId.isBlank() || loginPw == null || loginPw.isBlank()) {
            throw new IllegalArgumentException("login_id, login_pw는 필수입니다.");
        }

        return authService.login(loginId, loginPw);
	}
}
