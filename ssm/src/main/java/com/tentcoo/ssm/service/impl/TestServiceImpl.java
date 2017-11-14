package com.tentcoo.ssm.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tentcoo.ssm.dao.TestDao;
import com.tentcoo.ssm.entity.TestEntity;
import com.tentcoo.ssm.service.TestService;
@Service
public class TestServiceImpl implements TestService{
	
	@Resource
	private TestDao testDao;

	@Override
	@Transactional
	public void addTest(String name) {
		// TODO Auto-generated method stub
		testDao.addEntity(new TestEntity(name));
	}
	
}
