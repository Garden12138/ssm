package com.tentcoo.ssm.dao.test;

import static org.junit.Assert.*;

import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tentcoo.ssm.dao.TestDao;
import com.tentcoo.ssm.entity.TestEntity;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:config/SpringMVC.xml" ,"classpath:config/SpringDatasource.xml"})
public class TestDaoJUnit {
	
	@Resource
	private TestDao testDao;
	
	@Test
	public void test() {
		System.out.println("TestJUnit...");
	}
	
	@Test
	public void addEntityTest(){
		TestEntity test = new TestEntity();
		test.setName("testName1");
		testDao.addEntity(test);
	}
	
	@Test
	public void deleteEntityTest(){
		testDao.deleteEntity("8a8b834e5fba4753015fba4756ac0000");
	}
	
	@Test
	public void updateEntityTest(){
		TestEntity test = new TestEntity();
		test.setId("8a8b834e5fba4753015fba4756ac0000");
		test.setName("testName2");
		testDao.updateEntity(test);
	}
	
	@Test
	public void queryEntityTest(){
		TestEntity test = testDao.queryEntity("8a8b834e5fba4753015fba4756ac0000");
		System.out.println(test.toString());
	}
	
	@Test
	public void queryEntityListTest(){
		List<TestEntity> testList = testDao.queryEntityList();
		for(TestEntity test : testList){
			System.out.println(test.toString());
		}
	}

}
