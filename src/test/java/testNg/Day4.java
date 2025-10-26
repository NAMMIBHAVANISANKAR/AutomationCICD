package testNg;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameters;

public class Day4 {
    @Test
	public void webLoginHomeLoan() {
		System.out.println("Web login Home loan...");
		Assert.assertTrue(false);
	}
    
	@Test
	public void mobileLoginHomeLoan() {
		System.out.println("mobile login Home loan...");
		
	}
	@Test(groups= {"Smoke"})
	public void loginAPIHomeLoan() {
		System.out.println("APT Home loan");
	}
	@BeforeMethod
	public void bfMethod() {
		System.out.println("I will excute before every method");
	}
	@AfterMethod
	public void afMethod() {
		System.out.println("I will excute After every method");
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
	}
}
