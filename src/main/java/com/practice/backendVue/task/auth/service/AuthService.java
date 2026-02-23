package com.practice.backendVue.task.auth.service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import org.apache.ibatis.session.SqlSession;

/**
 * 
 * AuthService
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
@Service
@RequiredArgsConstructor
public class AuthService {

    private final SqlSession sqlSession;
    private final PasswordEncoder passwordEncoder;

    public Map<String, Object> login(String loginId, String loginPw) {
        Map<String, Object> param = new HashMap<>();
        param.put("login_id", loginId);

        Map<String, Object> user = sqlSession.selectOne("authDao.selectLoginUser", param);
        if (user == null) throw new RuntimeException("아이디 또는 비밀번호가 올바르지 않습니다.");

        String dbPw = (String) user.get("login_pw");

        // BCrypt 기준
        if (dbPw == null || !passwordEncoder.matches(loginPw, dbPw)) {
            throw new RuntimeException("아이디 또는 비밀번호가 올바르지 않습니다.");
        }

        // 응답에 login_pw는 절대 포함하지 않기
        Map<String, Object> res = new HashMap<>();
        res.put("accessToken", UUID.randomUUID().toString()); // MVP 토큰
        res.put("user_id", user.get("user_id"));
        res.put("user_nm", user.get("user_nm"));
        res.put("user_role", user.get("user_role"));

        return res;
    }
}