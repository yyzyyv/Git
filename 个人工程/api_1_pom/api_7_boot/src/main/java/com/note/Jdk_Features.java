package com.note;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Service;


//静态导入
import static java.lang.System.out;

@Slf4j
@Service
@SuppressWarnings(value= {"rawtypes","unused"})
public class Jdk_Features {
	
	public static void main(String[] args) {
		
		  out.println("max(3,5): ");
		  
		Jdk_Features jf = new Jdk_Features();
		
		jf.zdzzx();
		
	}
//	preface		前言
//	ready 		条件准备
//	before		旧版本
//	news		新版本特性
//	describe	反编译描述
//	range		适用范围
//	instance	扩展实例
	
	//TODO 自动拆装箱
	private void zdzzx() {
		log.info("/*********************** preface  ***********************/");
//		Java数据类型分两种：基本数据类型 和  引用数据类型(对象)
//		有时候我们需要将基本数据类型包装为对象进行处理
		log.info("/***********************  ready   ***********************/");
		log.info("/***********************  before  ***********************/");
		//int 转换为 Integer
		int i = 10;
		Integer integer = new Integer(i);

		//Integer 转换为 int
		Integer integer1 = new Integer(100);
		int i1 = integer1.intValue();
		log.info("/***********************   news   ***********************/");
		//int 转换为 Integer
		integer = 10;

		//Integer 转换为 int
		int i11 = integer;
		log.info("/*********************** describe ***********************/");
		integer = Integer.valueOf(10);
		i11 = integer.intValue();
		log.info("/***********************  range   ***********************/");
//		基本数据类型	封装类
//		int		Integer
//		byte	Byte
//		short	Short
//		long	Long
//		char	Character
//		double	Double
//		float	Float
//		boolean	Boolean
		log.info("/*********************** instance ***********************/");
	}

	//TODO Foreach
	private void foreach() {
		log.info("/*********************** preface  ***********************/");
//		增强for循环，新增一种循环语法，格式：for（ ： ） 
		log.info("/***********************  ready   ***********************/");
		List<String> list = new ArrayList<String>();
		list.add("111");
		list.add("222");
		list.add("333");
		log.info("/***********************  before  ***********************/");
		//JDK5 以前循环需要定义下标“index”并初始化，判断是否小于集合长度并自增，循环体还需要赋值
		for (int index = 0; index < list.size(); index++ ) {
		    String str = list.get(index);
		    System.out.println("str: " + str);
		}
		log.info("/***********************   news   ***********************/");
		//foreach 增强for循环只需要下面代码即可完成上面的操作。
		for (String str : list){
		    System.out.println("str:" + str);
		}
		//int数组 foreach 
		int[] ints = new int[]{1, 2, 3, 4, 5};
		for(int i : ints){
		    System.out.println("i: " + i);
		}
		log.info("/*********************** describe ***********************/");
		Iterator var4 = list.iterator();

		while(var4.hasNext()) {
			String str = (String)var4.next();
		    System.out.println("str:" + str);
		}
		
		ints = new int[]{1, 2, 3, 4, 5};
		int[] var9 = ints;
		int var41 = ints.length;

		for(int var5 = 0; var5 < var41; ++var5) {
		    int i = var9[var5];
		    System.out.println("i: " + i);
		}
		log.info("/***********************  range   ***********************/");
		log.info("/*********************** instance ***********************/");
		
	}
	//TODO 静态导入
	private void jtdr() {
		log.info("/*********************** preface  ***********************/");
//		静态导入可以将静态方法和静态变量通过 import static 和导包一样的方式直接导入，使用的时候无需使用类名即可直接访问
		log.info("/***********************  ready   ***********************/");
//		import static java.lang.System.out;
		log.info("/***********************  before  ***********************/");
		System.out.println("max(3,5): " );
		log.info("/***********************   news   ***********************/");
		 /*
		  *  使用静态导入 import static java.lang.System.out;
		  *  out.println 可以直接使用调用 而不再需要类System对象去调用
		  *  同时也支持*通配符
		  */
		out.println("max(3,5): " );
		
		log.info("/*********************** describe ***********************/");
		log.info("/***********************  range   ***********************/");
		log.info("/*********************** instance ***********************/");
	}
	
	//TODO 可变参数 Var args
	private void kbcs() {
		log.info("/*********************** preface  ***********************/");
//		当传入到方法的参数不固定时，就可以使用可变参数 格式：数据类型... 参数名
		log.info("/***********************  ready   ***********************/");
		log.info("/***********************  before  ***********************/");
//		 public static void main(String... args) {
//	        varArgs(1);
//	        varArgs(2,3);
//
//	        // ...
//
//	        varArgs(7,8,9,10,11);
//	    }
		log.info("/***********************   news   ***********************/");
	    // 可变参数的格式： 数据类型... 参数名
//	    public static void varArgs(int... ints) {
//	        for (int i : ints){
//	            System.out.println(i);
//	        }
//	    }
		log.info("/*********************** describe ***********************/");
		log.info("/***********************  range   ***********************/");
		log.info("/*********************** instance ***********************/");
	}
	
	//TODO 枚举
	private void mj() {
		log.info("/*********************** preface  ***********************/");
//		关键字enum表示枚举类型，它的作用相当于类声明中的class关键字，
//
//		注意事项：
//
//		1.不能含有public修饰的构造器，即构造器只能是private修饰，如果没有构造器编译器同样也会自动生成一个带private修饰无参默认构造器。；
//
//		2.所有的枚举值默认都是public static final 修饰的；
//
//		3.枚举值与值之间用逗号分割，最后一个用分号，如果枚举值后面没有任何东西该分号可以省略；
//
//		4.每一个枚举值就是一个枚举类型的实例；
//
//		5.枚举类型中可以定义带任意修饰符的非枚举值变量；
//
//		6.枚举值必须位于枚举类型的第一位置，即非枚举值必须位于枚举值之后；
//
//		7.枚举类型自带两个方法，values() 和 value(String name) 两个方法。
		log.info("/***********************  ready   ***********************/");
		log.info("/***********************  before  ***********************/");
		log.info("/***********************   news   ***********************/");
		//定义枚举类型
//		public enum SexEnum {
//		    MAN,WOMAN
//		}
		


//        SexEnum man = SexEnum.valueOf("MAN");
//        System.out.println("man: " + man);
//        SexEnum woman = SexEnum.valueOf("WOMAN");
//        System.out.println("woman: " + woman);
//
//        SexEnum[] sexEnums = SexEnum.values();
//        for (SexEnum sex : sexEnums) {
//            System.out.println("SexEnum: " + sex);
//        }
		log.info("/*********************** describe ***********************/");
//		public enum SexEnum {
//		    MAN,
//		    WOMAN;
//
//		    private SexEnum() {
//		    }
//		}
		log.info("/***********************  range   ***********************/");
		log.info("/*********************** instance ***********************/");
	}
	
	//TODO 格式化输出
	private void gshsc() {
		log.info("/*********************** preface  ***********************/");
		log.info("/***********************  ready   ***********************/");
		log.info("/***********************  before  ***********************/");
		log.info("/***********************   news   ***********************/");
		log.info("/*********************** describe ***********************/");
		log.info("/***********************  range   ***********************/");
		log.info("/*********************** instance ***********************/");
	}
	
	
	
	
	
	
	
	
	
	
	
	//TODO 
	private void aaaaaaaaa() {
		log.info("/*********************** preface  ***********************/");
		log.info("/***********************  ready   ***********************/");
		log.info("/***********************  before  ***********************/");
		log.info("/***********************   news   ***********************/");
		log.info("/*********************** describe ***********************/");
		log.info("/***********************  range   ***********************/");
		log.info("/*********************** instance ***********************/");
	}
	
}


























