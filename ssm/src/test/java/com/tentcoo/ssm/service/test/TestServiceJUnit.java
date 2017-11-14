package com.tentcoo.ssm.service.test;

import static org.junit.Assert.*;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tentcoo.ssm.service.TestService;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:config/SpringMVC.xml" ,"classpath:config/SpringDatasource.xml"})
public class TestServiceJUnit {

	@Resource
	private TestService testService;
	
	@Test
	public void test() {
		System.out.println("TestServiceJUnit...");
	}

	@Test
	public void addTestTest(){
		testService.addTest("testName1");
	}
}
