package e_commersweb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Already_Registred {
	WebDriver Browser;
	String Email;
	String pass;
	public Already_Registred(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void Already_registred(String Email,String pass){
		this.Email = Email;
		this.pass = pass;
		 Browser.manage().window().maximize();
		 WebElement sigin = Browser.findElement(By.className("login"));
		 sigin.click();
		 WebElement Email_add = Browser.findElement(By.id("email"));
		 Email_add.sendKeys(Email);
		 Browser.findElement(By.id("passwd")).sendKeys(pass);
		 Browser.findElement(By.id("SubmitLogin")).click();	 
	 }
}
