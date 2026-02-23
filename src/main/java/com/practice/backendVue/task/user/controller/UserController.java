package com.practice.backendVue.task.user.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.backendVue.task.user.service.UserService;

import lombok.RequiredArgsConstructor;

/**
 * 
 * UserController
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
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    /**
     * 조회
     * @return
     */
    @GetMapping("/list")
    public List<Map<String, Object>> list() {
        return userService.list();
    }
    
    /**
     * 추가
     * @param params
     * @return
     */
    @PostMapping("/insert")
    public int add(@RequestBody List<Map<String, Object>> params) {
        return userService.add(params);
    }

    /**
     * 수정
     * @param params
     * @return
     */
    @PostMapping("/update")
    public int update(@RequestBody List<Map<String, Object>> params) {
        return userService.update(params);
    }

    /**
     * 삭제
     * @param params
     * @return
     */
    @PostMapping("/delete")
    public int delete(@RequestBody List<Map<String, Object>> params) {
        return userService.delete(params);
    }
}