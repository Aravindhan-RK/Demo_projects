package openingwebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class bylink_text {
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver drive = new ChromeDriver();
		drive .get("https://www.google.com/");
		//String link = drive .findElement(By.linkText("About")).getText();
		String link = drive .findElement(By.linkText("Google search")).getText();// it throws error:NoSuchElementException
		System.out.println(link);
		//drive.close();
	}
}
