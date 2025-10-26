package com.ecommerceWebsite;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjectModel.CartPage;
import com.pageObjectModel.CheckOutPage;
import com.pageObjectModel.ConfirmationPage;
import com.pageObjectModel.LandingPage;
import com.pageObjectModel.ProductCatlogue;
import com.testComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {
    @Test
	public void submitOrder() throws InterruptedException, IOException {
		String userName = "nagashankar419@gmail.com";
		String password = "Shankar@123";
		String productName = "ZARA COAT 3";
//		WebDriverManger.chromedriver().setup();
		
		ProductCatlogue productCatLogue = landingpage.loginApplication(userName, password);
		
		List<WebElement>products = productCatLogue.getProductList();
		productCatLogue.addProductToCart(productName);
		CartPage cartPage = productCatLogue.goToCart();
		
		Boolean match = cartPage.verifyProductDisplay(productName);
	
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.checkOutPage();
        checkOutPage.selectCountry("india");
        
        ConfirmationPage confirmationPage = checkOutPage.submitOrder();
        String confirmMessage = confirmationPage.getConfirmationmessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}


}
