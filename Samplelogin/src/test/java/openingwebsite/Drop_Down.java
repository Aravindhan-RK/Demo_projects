package openingwebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop_Down {
	public static void main(String[] args) {
		WebDriver chrome = new ChromeDriver();
		chrome.get("https://practice.expandtesting.com/dropdown");
		WebElement option = chrome.findElement(By.id("dropdown"));
		Select sel = new Select(option);
		sel.selectByIndex(1);
		
		
	}
	
}
