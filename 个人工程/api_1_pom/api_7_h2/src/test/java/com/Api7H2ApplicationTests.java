package com;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = Api7H2Application.class)
public class Api7H2ApplicationTests {

	public static void main(String[] args) {
		String a = "AJLB_BM";
		System.err.println(a.endsWith("_BM"));
		
		System.err.println(a.subSequence(0, a.length()-3)+"_DM");
	}
	@Test
	public void contextLoads() {
	}

}
