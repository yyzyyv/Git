package com.iloomo.entity.system;

import java.io.Serializable;
import java.util.List;

/**
 * 
* 类名称：菜单
* 类描述： 
  * 作者单位：
* 联系方式：
* 创建时间：2015年7月27日
* @version 2.0
 */
public class Menu implements Serializable {
	
	private String menu_id;		//菜单ID
	private String menu_name;	//菜单名称
	private String menu_url;	//链接
	private String parent_id;	//上级菜单ID
	private String menu_order;	//排序
	private String menu_icon;	//图标
	private String menu_type;	//类型
	private String menu_state;	//菜单状态
	private String target;
	private List<Menu> subMenu;
	private boolean hasMenu = false;
	
	public String getmenu_id() {
		return menu_id;
	}
	public void setmenu_id(String mENU_ID) {
		menu_id = mENU_ID;
	}
	public String getmenu_name() {
		return menu_name;
	}
	public void setmenu_name(String mENU_NAME) {
		menu_name = mENU_NAME;
	}
	public String getmenu_url() {
		return menu_url;
	}
	public void setmenu_url(String mENU_URL) {
		menu_url = mENU_URL;
	}
	public String getparent_id() {
		return parent_id;
	}
	public void setparent_id(String pARENT_ID) {
		parent_id = pARENT_ID;
	}
	public String getmenu_order() {
		return menu_order;
	}
	public void setmenu_order(String mENU_ORDER) {
		menu_order = mENU_ORDER;
	}
	public List<Menu> getSubMenu() {
		return subMenu;
	}
	public void setSubMenu(List<Menu> subMenu) {
		this.subMenu = subMenu;
	}
	public boolean isHasMenu() {
		return hasMenu;
	}
	public void setHasMenu(boolean hasMenu) {
		this.hasMenu = hasMenu;
	}
	public String getTarget() {
		return target;
	}
	public void setTarget(String target) {
		this.target = target;
	}
	public String getmenu_icon() {
		return menu_icon;
	}
	public void setmenu_icon(String mENU_ICON) {
		menu_icon = mENU_ICON;
	}
	public String getmenu_type() {
		return menu_type;
	}
	public void setmenu_type(String mENU_TYPE) {
		menu_type = mENU_TYPE;
	}
	public String getmenu_state() {
		return menu_state;
	}
	public void setmenu_state(String mENU_STATE) {
		menu_state = mENU_STATE;
	}
}
