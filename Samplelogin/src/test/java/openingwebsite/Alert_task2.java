package openingwebsite;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver chrome = new ChromeDriver();
		chrome.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		WebElement button = chrome.findElement(By.xpath("//div[@class=\"d-flex justify-content-between mt-4\"][2]/button"));
		button.click();
		Alert al = chrome.switchTo().alert();
		String AlertText = al.getText();
		System.out.println(AlertText);
		al.accept();
		chrome.close(); 
	}
	}

