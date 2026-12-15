package com.iloomo.entity;


/**
 * 系统中所有实体类必须继承的接口，此为顶级接口，负责清理实体类中的字段数据。
 * 2016年3月21日 17:14:03
 */
public interface ClearBean {
	/**
	 * 清空实体类的属性的值
	 */
	void clear();
}
