package openingwebsite;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class popup_window {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "https://www.tutorialspoint.com/selenium/practice/browser-windows.php";
		WebDriver browser = new ChromeDriver();
		browser.get(url);
		String parentwindow = browser.getWindowHandle();
		System.out.println("Parent window:"+parentwindow);
		browser .findElement(By.xpath("//button[@ title='New Tab']")).click();
		Set<String> handel = browser.getWindowHandles();
		for(String handels:handel) {
			if(!handels.equals(parentwindow)) {
				browser.switchTo().window(handels);
				System.out.println("Second url:"+browser.getCurrentUrl());
			
			}
		}
		
	}
}
