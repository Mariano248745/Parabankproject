package webdriver;

import org.testng.annotations.Test;
import pages.RegisterPage;

public class RegisterTest extends BaseClass {

    @Test
    public void signUpSuccess() throws InterruptedException {
    	
        // 1. RegisterPage
        RegisterPage rp = new RegisterPage(driver);
        rp.RegisterFunction();  // <-- only call once
    }
}
