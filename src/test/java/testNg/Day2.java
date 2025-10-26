package testNg;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day2 {
	@Test(groups = {"Smoke"})
     public void plone() {
    	    System.out.println("good");
     }
	@BeforeTest
    public void excuteFirst() {
    	System.out.println("//// I will excute Before Test ////");
    }
	@AfterTest
    public void excuteLast() {
    	System.out.println("\\\\ I will excute After Test\\\\");
    }
	@Parameters({"UserName"})
	@Test
	public void precovery(String pass) {
		System.out.println("lone cleared");
		System.out.println(pass);
	}
	@Test(dataProvider = "getData")
	public void dataProvided(String name, String password ) {
		System.out.println("This method has dataProvided Knowledge");
		System.out.println(name);
		System.out.println(password);
	}
	@DataProvider
	public Object[][] getData() {
		Object[][] data = new Object[3][2];
		data[0][0] = "firstname";
		data[0][1] = "firstpass";
		data[1][0] = "secname";
		data[1][1] = "secpass";
		data[2][0] = "thirdname";
		data[2][1] = "thirdpass";
		return data;
	}
}
