package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void LoginFunction(String UserNameVal, String PasswordVal) {
    	
    	// 2. Enter username
    	WebElement userName = driver.findElement(By.name("username"));
    	userName.sendKeys(UserNameVal);
    	
    	// 3. Enter password
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys(PasswordVal);
        
        // 4. Click login button
        WebElement logIn = driver.findElement(By.xpath("//input[@value='Log In']"));
        logIn.click();
    }

    public String MessageValidation() {
    	 WebElement message = driver.findElement(By.cssSelector("#rightPanel .title"));
    	 return message.getText();
    }
}
