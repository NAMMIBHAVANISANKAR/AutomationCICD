package com.pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.reuseableCodes.AbstractComponent;

public class LandingPage extends AbstractComponent{

	 WebDriver driver;
	 public LandingPage(WebDriver driver) {
		    super(driver);
			this.driver = driver;
			PageFactory.initElements(driver,this);
		}
	 
	 @FindBy(id="userEmail")//PageFatory
	 WebElement userEmail;//WebElement userEmail = driver.findElement(By.id("userEmail"));
	 
	 @FindBy(id="userPassword") //driver.findElement(By.id("userPassword")).sendKeys(password);
	 WebElement passwordEle;
	 
	 @FindBy(id="login") //driver.findElement(By.className("login-btn")).click();
	 WebElement submit;
	 
	 @FindBy(css="[class*='flyInOut']")
	 WebElement errorMessage;
	 
	 public ProductCatlogue loginApplication(String email, String password) {
		 userEmail.sendKeys(email);
		 passwordEle.sendKeys(password);
		 submit.click();
		 ProductCatlogue productCatLogue = new ProductCatlogue(driver);
		 return productCatLogue;
	 }
	 
	 public WebElement errorMesage() {
		 waitForWebElementToAppear(errorMessage);
		 errorMessage.getText();
		 return errorMessage;
	 }
	 public void goTo() {
		 driver.get("https://rahulshettyacademy.com/client/");
	 }
	 

}
