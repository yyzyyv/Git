package com.iloomo.entity.system;

import java.io.Serializable;

/**
 * 
* 类名称：角色
* 类描述： 
  * 作者单位：
* 联系方式：
* 创建时间：2014年3月10日
* @version 1.0
 */
public class Role implements Serializable {
	private String id;
	private String role_name;
	private String rights;
	private String parent_id;
	private String add_qx;
	private String del_qx;
	private String edit_qx;
	private String cha_qx;

	public String getRole_id() {
		return id;
	}

	public void setRole_id(String id) {
		this.id = id;
	}

	public String getRole_name() {
		return role_name;
	}

	public void setRole_name(String role_name) {
		this.role_name = role_name;
	}

	public String getRights() {
		return rights;
	}

	public void setRights(String rights) {
		this.rights = rights;
	}

	public String getParent_id() {
		return parent_id;
	}

	public void setParent_id(String parent_id) {
		this.parent_id = parent_id;
	}

	public String getAdd_qx() {
		return add_qx;
	}

	public void setAdd_qx(String add_qx) {
		this.add_qx = add_qx;
	}

	public String getDel_qx() {
		return del_qx;
	}

	public void setDel_qx(String del_qx) {
		this.del_qx = del_qx;
	}

	public String getEdit_qx() {
		return edit_qx;
	}

	public void setEdit_qx(String edit_qx) {
		this.edit_qx = edit_qx;
	}

	public String getCha_qx() {
		return cha_qx;
	}

	public void setCha_qx(String cha_qx) {
		this.cha_qx = cha_qx;
	}
}
