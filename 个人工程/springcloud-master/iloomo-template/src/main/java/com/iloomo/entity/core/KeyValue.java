package com.iloomo.entity.core;
/** 
 * 说明： 
 * 创建人：system
 * 创建时间：2020-02-13
 * @version
 */
public class KeyValue{
    	//
		private int id;
    	//来源名称
		private String name;
    	//Type数不能重复,Type相同时value值不能相同
		private int type;
    	//
		private String value;
    	//
		private String add_time;
    	//
		private String update_time;
    	//是否删除，0为显示，1为删除
		private String is_delete;
    	//公共资源的id
		private int resources_id;
    
		public int getId(){
			return id;
		}
		public void setId(int id){
			this.id = id;
		}
		public String getName(){
			return name;
		}
		public void setName(String name){
			this.name = name;
		}
		public int getType(){
			return type;
		}
		public void setType(int type){
			this.type = type;
		}
		public String getValue(){
			return value;
		}
		public void setValue(String value){
			this.value = value;
		}
		public String getAdd_time(){
			return add_time;
		}
		public void setAdd_time(String add_time){
			this.add_time = add_time;
		}
		public String getUpdate_time(){
			return update_time;
		}
		public void setUpdate_time(String update_time){
			this.update_time = update_time;
		}
		public String getIs_delete(){
			return is_delete;
		}
		public void setIs_delete(String is_delete){
			this.is_delete = is_delete;
		}
		public int getResources_id(){
			return resources_id;
		}
		public void setResources_id(int resources_id){
			this.resources_id = resources_id;
		}
   
}
