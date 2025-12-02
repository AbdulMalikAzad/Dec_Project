package com.Testing_TestNG;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Demo_TestNG {
	
	@Test
	public void demo() {
		System.out.println("TestNG is running");	
		
	}
	@AfterSuite
	public void demo1() {
		System.out.println("After Suite is running");
	}
	@AfterTest
	public void demo3() {
		System.out.println("After Suite is running");
	}
	@BeforeSuite
	public void demo2() {
		System.out.println("Before Suite is running");
	}

}
