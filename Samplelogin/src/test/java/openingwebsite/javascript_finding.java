package openingwebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascript_finding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver chrome = new ChromeDriver();
		chrome.get("");
		WebElement element = chrome.findElement(By.xpath("//a[text()='tutorils'])[3]"));
		JavascriptExecutor js = (JavascriptExecutor)chrome;
		js.executeScript("argument[0].click();",element);
		//scroll the window to in vertical in pixels
		//js.executeScript("window.scrollBy(0,1000);");
		js.executeScript("arguments[0].scrollintoView(true);",element );
	}

}
