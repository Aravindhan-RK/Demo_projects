package Project;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Login_page {
	WebDriver Browser;
	public Login_page(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void login_user(String Username,String password) throws IOException {
		
	    WebElement User =  Browser.findElement(By.cssSelector("input[type='text']"));
	   	User.sendKeys(Username);
		Browser.findElement(By.cssSelector("input[type='password']")).sendKeys(password);//Password	
	    Browser.findElement(By.cssSelector("input[value=\"Log In\"]")).click();//Click_login
	}
}
