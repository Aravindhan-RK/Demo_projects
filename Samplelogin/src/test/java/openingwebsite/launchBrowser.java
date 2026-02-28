package openingwebsite;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class launchBrowser {
	public static void main(String[] args) {
		//to setup the driver for chrome browser
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.firefox.com/");//it used to open the webpage
		//driver.navigate().to("https://www.google.com"); // another method open a website
		String url = driver.getCurrentUrl(); //to print url
		String title = driver.getTitle();// to print title
		System.out.println(url);
		System.out.println(title);
//		driver.close();// to close the current browser
//		driver.quit();// to close all browser in window
	}
}
 