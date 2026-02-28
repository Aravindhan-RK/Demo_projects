package openingwebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class selenium_task {
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver drive = new ChromeDriver();
		drive.manage().window().maximize();
		drive.get("https://www.demoblaze.com/");
		//WebElement phonename = drive.findElement(By.xpath("//a[text()='Samsung galaxy s6']"));
		
		//System.out.println(phonename.getText());
		Thread.sleep(2000);
	WebElement phonename = drive.findElement(By.cssSelector("a.hrefch"));
	System.out.println(phonename.getText());
	drive.close();
	}
}
