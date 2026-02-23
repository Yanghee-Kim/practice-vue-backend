package com.practice.backendVue.task.menu.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuService {

	private final SqlSession sqlSession;
	
	/**
     * 조회
     * @return
     */
    public List<Map<String, Object>> list(Map<String, Object> params) {
        return sqlSession.selectList("menuDao.selectList", params);
    }
}
