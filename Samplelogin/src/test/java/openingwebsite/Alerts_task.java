package openingwebsite;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts_task {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver chrome = new ChromeDriver();
		chrome.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		WebElement button = chrome.findElement(By.xpath("//div[@class=\"d-flex justify-content-between mt-4\"][1]/button"));
		button.click();
		Thread.sleep(5000);
		Alert al = chrome.switchTo().alert();
		String AlertText = al.getText();
		System.out.println(AlertText);
		al.accept();
		chrome.close(); 
	}
}
