package com.testComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.pageObjectModel.LandingPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingpage;

	public WebDriver initializeDriver() throws IOException {
		Properties prop = new Properties();
		String path = System.getProperty("user.dir") + "C:\\Users\\nagas\\eclipse-workspace\\testNgPractice\\src\\test\\java\\com\\resources";
		FileInputStream fis = new FileInputStream(path);
//		InputStream input = getClass().getClassLoader()
//			    .getResourceAsStream("C:\\Users\\nagas\\eclipse-workspace\\testNgPractice\\src\\test\\java\\com\\resource");
//			prop.load(input);

		prop.load(fis);
		String browserName = prop.getProperty("browser");
		if (browserName.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (browserName.equals("firefox")) {
			// use firefox code that should provided by us
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	@BeforeMethod
	public LandingPage launchApplication() throws IOException {
		driver  = initializeDriver();
		landingpage = new LandingPage(driver);
		landingpage.goTo();
		return landingpage;
	}
	
	@AfterMethod
	public void tearDown() {
		driver.close();
	}
}
