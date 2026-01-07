package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void RegisterFunction() {
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.id("customer.firstName")).sendKeys("Florence");
        driver.findElement(By.id("customer.lastName")).sendKeys("Mariano");
        driver.findElement(By.id("customer.address.street")).sendKeys("Manila");
        driver.findElement(By.id("customer.address.city")).sendKeys("Manila");
        driver.findElement(By.id("customer.address.state")).sendKeys("PH");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("1009");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("09123456789");
        driver.findElement(By.id("customer.ssn")).sendKeys("1234");
        driver.findElement(By.id("customer.username")).sendKeys("florence");
        driver.findElement(By.id("customer.password")).sendKeys("secret");
        driver.findElement(By.id("repeatedPassword")).sendKeys("secret");
        driver.findElement(By.xpath("//input[@value='Register']")).click();
    }
}
