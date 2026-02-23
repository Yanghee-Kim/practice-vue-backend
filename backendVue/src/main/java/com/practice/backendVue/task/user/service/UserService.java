package com.practice.backendVue.task.user.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

/**
 * 
 * UserService
 *
 * @author  김양희
 * @since   2026. 2. 9.
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 * 수정일         수정자        수정내용
 * ----------   --------    ---------------------------
 * 2026. 2. 9.   김양희       최초 생성
 *
 * </pre>
 */
@Service
@RequiredArgsConstructor
public class UserService {
	
    private final SqlSession sqlSession;
    private final PasswordEncoder passwordEncoder;

    /**
     * 조회
     * @return
     */
    public List<Map<String, Object>> list() {
        return sqlSession.selectList("userDao.selectList");
    }
    
    /**
     * 추가
     * @param params
     * @return
     */
    public int add(List<Map<String, Object>> params) {
        int result = 0;
        String encPw = passwordEncoder.encode("1234");
        
        for (Map<String, Object> param : params) {
        	param.put("login_pw", encPw);
            result += sqlSession.insert("userDao.insertUser", param);
        }
        
        return result;
    }
    
    /**
     * 수정
     * @param params
     * @return
     */
    public int update(List<Map<String, Object>> params) {
        int result = 0;
        
        for (Map<String, Object> param : params) {
            result += sqlSession.update("userDao.updateUser", param);
        }
        
        return result;
    }
    
    /**
     * 삭제
     * @param params
     * @return
     */
    public int delete(List<Map<String, Object>> params) {
        int result = 0;
        
        for (Map<String, Object> param : params) {
            result += sqlSession.delete("userDao.deleteUser", param);
        }
        
        return result;
    }
}