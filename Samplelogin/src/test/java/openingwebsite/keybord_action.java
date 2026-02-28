package openingwebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keybord_action {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="https://www.saucedemo.com/";
		WebDriver chrome = new ChromeDriver();
		chrome.get(url);
		WebElement user = chrome.findElement(By.id("user-name"));
		Actions action = new Actions(chrome);
		// in this entering the username in caps letter;
//		action.keyDown(Keys.SHIFT).sendKeys(user,"standard_user")
//		      .keyUp(Keys.SHIFT).build().perform();
		action.sendKeys(user,"standard_user").perform();
		//in this we don't want to find elements in html it automaticaly go to next tab
		action.sendKeys(Keys.TAB,"secret_sauce").perform();
		action.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();
		
	}
}
