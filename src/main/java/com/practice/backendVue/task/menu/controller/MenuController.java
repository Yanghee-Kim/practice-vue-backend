package com.practice.backendVue.task.menu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.backendVue.task.menu.service.MenuService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/menus")
public class MenuController {

	private final MenuService menuService;
	
	/**
     * 조회
     * @return
     */
    @PostMapping
    public List<Map<String, Object>> list(@RequestBody Map<String, Object> params) {
        return menuService.list(params);
    }
}
