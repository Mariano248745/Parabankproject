package webdriver;

import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void LoginSuccessTest() throws InterruptedException {
        
        LoginPage lp = new LoginPage(driver); 
        lp.LoginFunction("florence", "secret123");

        lp.MessageValidation();
    }   

    @Test
    public void LoginFailureTest() throws InterruptedException {

        LoginPage lp = new LoginPage(driver);  
        lp.LoginFunction("Florence", "InvalidPassword!");
        
        lp.MessageValidation();
    }
}
