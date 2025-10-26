package com.pageObjectModel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.reuseableCodes.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//div[@class='cartSection']/h3")
	List<WebElement> cartProduct;

	@FindBy(xpath = "//*[@class='totalRow']/button")
	WebElement checkOutEle;
	 
    public Boolean verifyProductDisplay(String productName) {
    	    Boolean match = cartProduct.stream().anyMatch(c -> c.getText().equalsIgnoreCase("ZARA COAT 3"));
		return match;
    	
    }
    
    public CheckOutPage checkOutPage() {
    	   checkOutEle.click();
    	   return new CheckOutPage(driver);
    }

}
