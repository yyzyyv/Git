package org.api_test;

public class aa {
	// 该方法实现如果字符串s的位数不够l个，则在其前补0，以够位数
	// s:字符串，l字符串的长度,如s为1，l=6应写成000001,s=20,l=8应写成00000020
	public static String addZero(String s, int l) {
		if (s.length() != l) {
			for (int i = 0; i < l - s.length(); i++) {
				s = "0" + s;
			}
		}
		return s;
	}

	// 之所以将各位数分开，而不是直接用
	// 0-999999999是因为当六位数到999999后，直接
	// 是七位字符1000000，而实际还要经过0000000等
	public static void main(String[] args) {
		// 打印所有 可能的 六位数密码000000-999999
		String real = "303030";// 用户设的密码
		String s = "";// 破解出的密码，
		String p;// 破解过程中产生的各位数
		for (int i = 0; i <= 999999; i++) {// 暴力遍历出用户密码
			// 整型转为字符串可直接在其后加""
			p = addZero(i + "", 6);
			if (p.equals(real)) {
				s = p;
				System.out.println("执行" + (i + 1) + "已破解该密码，为" + s);
				break; // 退出循环
			}
			System.out.println(p);
		}
		// 六位数遍历完，同样方法遍历七位数
		if (s.equals("")) {// 说明在六位数中未找到
			for (int i = 0; i <= 9999999; i++) {// 暴力遍历出用户密码
				// 整型转为字符串可直接在其后加""
				p = addZero(i + "", 7);
				if (p.equals(real)) {
					s = p;
					System.out.println("执行" + (i + 1) + "已破解该密码，为" + s);
					break; // 退出循环
				}
				System.out.println(p);
			}
		}
		// ......其他位数与以上类似，在此不再一一赘述。其中如果是验证码的话，常见的有四位验证码和六位验证码，只需要执行
		// 对应位数的循环即可。
	}
}