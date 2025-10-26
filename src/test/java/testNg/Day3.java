package testNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Day3 {
	// dependensOnMethod,enabled,timeOut are all comes under help attribut
    @Test(enabled=false)// enabled is to skip the method if it has any bug that we already know it
	public void webLoginCarLoan() {
		System.out.println("Web login car loan...");
	}
   
	@Test//(groups= {"Smoke"})
	public void mobileLoginCarLoan() {
		System.out.println("mobile login car loan...");
	}
	@BeforeClass
	public void bfClass() {
		System.out.println("<<<It will excute before class >>>");
	}
	@AfterClass 
	public void afClass() {  // using depends code does not follow the alphabetical order
		System.out.println("### It will excute after class ###");
	}
	
	@Test(dependsOnMethods= {"logOut"}) 
	public void loginAPIcarLoan() {
		System.out.println("APT car loan");
	}
	
	@Test(timeOut=4000) // if you have aware that particular method is taking more time to excute
	public void logOut() {
		System.out.println("Log Out the application");
	}
}
