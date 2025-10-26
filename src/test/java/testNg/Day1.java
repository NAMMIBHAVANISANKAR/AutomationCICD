package testNg;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day1 {
	@Parameters({"URL"})
    @Test
	public void Demo(String demName) {
		System.out.println("Hello");
		System.out.println(demName);
		
	}
    @Parameters({"URL","UserName"})
    @Test(groups= {"Smoke"})
    public void Demotwo(String urlname, String password) {
    	System.out.println("bye");
    	System.out.println(urlname);
    	System.out.println(password);
    }
    
    @BeforeSuite
    public void bfSuite(){
    	System.out.println("I will excute before Suite");
    	
    }
    @AfterSuite
    public void afSuite()
    {
    	System.out.println("I will excute after Suite");
    }

}
