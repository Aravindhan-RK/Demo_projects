package Pageobject_Model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_page {
	WebDriver driver;
	 public Login_page(WebDriver driver) {
		this.driver = driver;
		
	}
	public void logintopage(String username,String password) {
		driver.findElement(By.id("user-name")).sendKeys("username");
		driver.findElement(By.id("password")).sendKeys("password");
		driver.findElement(By.id("login-button")).click();
	}
	public void closeBrowser() {
		driver.quit();
	}
	
}
