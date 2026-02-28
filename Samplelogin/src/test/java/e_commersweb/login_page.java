package e_commersweb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class login_page {
	WebDriver Browser;
	public login_page(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void login() {
		WebElement logout = Browser.findElement(By.className("logout"));
		logout.click();
	}
}
