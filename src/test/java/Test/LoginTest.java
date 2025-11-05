package Test;

import java.io.IOException;



import org.testng.annotations.Test;

import BasePage.BaseTest;
import Pages.LoginPage;

public class LoginTest extends BaseTest {
	
	 public LoginPage loginPage;
	 

	
    @Test
    public void  testLoginButtonDisabledWhenFieldAreEmpty() throws InterruptedException, IOException
    {
    	LoginPage loginPage = new LoginPage(driver);
    	loginPage.testEmptyFieldsLogin();
    }
    
    @Test
    public void PasswordMaskedbutton() throws InterruptedException 
    {
    	LoginPage loginPage = new LoginPage(driver);
    	loginPage.testPasswordToggle();
    	
    }
    
    @Test
    public void testinvalidLoginShowErrorMsg() throws InterruptedException, IOException {
    	LoginPage loginPage = new LoginPage(driver);
    	loginPage.testInvalidLogin();
    }
    
    @Test
    public void testElementPresence() throws IOException {
     LoginPage	loginPage= new LoginPage(driver);
     loginPage.testElementPresence();
    
    }
  
    
}
