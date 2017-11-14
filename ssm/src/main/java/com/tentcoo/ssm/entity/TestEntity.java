package com.tentcoo.ssm.entity;

import org.apache.ibatis.type.Alias;

@Alias("TestEntity")
public class TestEntity {
	
	private String id;
	private String name;
	public TestEntity(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}	
	public TestEntity(String name) {
		super();
		this.name = name;
	}
	public TestEntity() {
		super();
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "TestEntity [id=" + id + ", name=" + name + "]";
	}
}
