package com.tentcoo.ssm.dao;
import java.util.List;
import com.tentcoo.ssm.entity.TestEntity;

/**
 * Test实体数据访问层接口
 * @author Garden
 * 2017年11月14日
 */
public interface TestDao {

	/**
	 * 添加实体
	 * @param t
	 */
	public void addEntity(TestEntity test);
	
	/**
	 * 删除实体
	 * @param t
	 */
	public void deleteEntity(String id);
	
	/**
	 * 更新实体
	 * @param t
	 */
	public void updateEntity(TestEntity test);
	
	/**
	 * 查询实体
	 * @param id
	 */
	public TestEntity queryEntity(String id);
	
	/**
	 * 查询实体集合
	 */
	public List<TestEntity> queryEntityList();
}
