package Pageobject_Model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import Pageobject_Model.Login_page;

public class page_Factor_mathod {
	
	static WebDriver driver;
	
	static void login() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Login_page login = new Login_page(driver);
		login.logintopage("standard_user","secret_sauce");
		login.closeBrowser();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		login();
	}

}
