package Pages;

import java.io.IOException;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import BasePage.Screenshots;

public class LoginPage {
	
	public WebDriver driver;
	public WebDriverWait wait;
	  
	By userId = By.id("formEmail");
	By password = By.id("formPassword");
	By loginBtn = By.cssSelector("button[type='submit']");
	By  eyeIcon = By.xpath("//img[contains(@alt,'Password')]");

	By errorMsg = By.xpath("//p[@class='normal-text']");
	By PageTittle= By.className("login-janitri-logo");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}

	public void enterUserId(String userInput) {
		
		driver.findElement(userId).sendKeys("testuser@gmail.com");
	}
	
	public void enterPassword(String Password)
	{
		driver.findElement(password).sendKeys("Test@123");
	}
	 
	public void ClickLogin() 
	{
		driver.findElement(loginBtn).click();
	}
    
	public boolean isLoginButtonEnabled()
	{
		return driver.findElement(loginBtn).isEnabled();
	}
	
	public boolean  togglePasswordVisibility() throws InterruptedException
	{
		Thread.sleep(5000);
		//driver.findElement(eyeIcon).click();
		//return false;
		
		WebElement toggleBtn = wait.until(ExpectedConditions.elementToBeClickable(eyeIcon));
		toggleBtn.click();
		return false;


	}
	
	public boolean isPasswordMasked() throws InterruptedException
	{
		Thread.sleep(5000);
		String type = driver.findElement(password).getAttribute("type");
		return "password".equalsIgnoreCase(type);
	}
	
	public String getErrorMessage()
	{
		return driver.findElement(errorMsg).getText().trim();
	}
	
	public void testEmptyFieldsLogin() throws InterruptedException, IOException
	{
		  Thread.sleep(2000);
        Assert.assertTrue(isLoginButtonEnabled(), 
            "Login button should be disabled when fields are empty.");
      
        Assert.assertTrue(driver.findElement(userId).isDisplayed(), "User ID field should be visible.");
        Assert.assertTrue(driver.findElement(password).isDisplayed(), "Password field should be visible.");
        
        Screenshots.takeScreenShot(driver,"emptyLogin");
    }
	
     public void testInvalidLogin() throws InterruptedException, IOException {
	        enterUserId("user@2333");
	        Thread.sleep(2000);
	        enterPassword("wrongpass123");
	        Thread.sleep(2000);
	        ClickLogin();
	        
	        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='normal-text']")));
	        String capturedMessage = error.getText();
	        
	        System.out.println("Captured Message : " + capturedMessage);
	        Assert.assertTrue(
	                capturedMessage.toLowerCase().contains("invalid") ||
	                capturedMessage.toLowerCase().contains("error"),
	                "❌ Error message should be displayed for invalid login."
	            );
	        
	        Screenshots.takeScreenShot(driver,"invalidLogin");
	        
	    }
     
     public void testPasswordToggle() throws InterruptedException
     {
    	   enterPassword("testPassword");
    	   Thread.sleep(2000);
    	   	Assert.assertTrue(isPasswordMasked(), "password should be masked initially");
    	    Thread.sleep(2000);
    	    togglePasswordVisibility();
    	    
    	    Assert.assertFalse(isPasswordMasked(), "password should be unmasked after toggle");
    	    Thread.sleep(2000);
    	    togglePasswordVisibility();
    	    
    	    Assert.assertTrue(isPasswordMasked(), "password should be masked again after toggle");
     }
     
     
     public void testElementPresence() throws IOException {
    	 Assert.assertTrue(driver.findElement(PageTittle).isDisplayed(), "Page title/logo should be present");
    	 Assert.assertTrue(driver.findElement(userId).isDisplayed(), "User ID input should be present");
    	 Assert.assertTrue(driver.findElement(password).isDisplayed(), "Password input should be present");
        
    	 Screenshots.takeScreenShot(driver,"elementpresence");
    	 
     }
}
