package com.tentcoo.ssm.controller;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tentcoo.ssm.service.TestService;

@Controller
public class testController {
	
	@Resource
	private TestService testService;
	
	@RequestMapping(value="test")
	public String test(){
		return "welcome";
	}
	
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "test/add", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> add(HttpServletRequest request,HttpServletResponse response,String name){
		Map<Object,Object> res = new HashMap<Object,Object>();
		testService.addTest(name);
		res.put("status", "accept");
		return res;
	}
	
}
