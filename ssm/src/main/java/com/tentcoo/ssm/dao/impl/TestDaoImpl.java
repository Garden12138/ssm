package com.tentcoo.ssm.dao.impl;

import java.io.Serializable;
import java.util.List;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import com.tentcoo.ssm.base.mybatis.UUIDGenerator;
import com.tentcoo.ssm.dao.TestDao;
import com.tentcoo.ssm.entity.TestEntity;


@Repository
public class TestDaoImpl implements TestDao{

	@Resource
	private SqlSessionTemplate sqlSessionTemplate;
	
	@Resource
	private UUIDGenerator uuidGenerator;

	@Override
	public void addEntity(TestEntity test) {
		// TODO Auto-generated method stub
		test.setId(uuidGenerator.generateUUID());
		sqlSessionTemplate.insert("TestDao.addEntity",test);
	}

	@Override
	public void deleteEntity(String id) {
		// TODO Auto-generated method stub
		sqlSessionTemplate.delete("TestDao.deleteEntity", id);
	}

	@Override
	public void updateEntity(TestEntity test) {
		// TODO Auto-generated method stub
		sqlSessionTemplate.update("TestDao.updateEntity", test);
	}

	@Override
	public TestEntity queryEntity(String id) {
		// TODO Auto-generated method stub
		return sqlSessionTemplate.selectOne("TestDao.queryEntity", id);
	}

	@Override
	public List<TestEntity> queryEntityList() {
		// TODO Auto-generated method stub
		return sqlSessionTemplate.selectList("TestDao.queryEntityList");
	}
}
