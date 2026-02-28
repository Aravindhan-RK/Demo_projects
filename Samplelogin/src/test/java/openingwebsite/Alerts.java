package openingwebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {
	public static void main(String [] args) {
		WebDriver chrome = new ChromeDriver();
		chrome.get("https://demo.automationtesting.in/Alerts.html");
		WebElement button = chrome.findElement(By.className("btn-danger"));
		button.click();
		Alert al = chrome.switchTo().alert();
		String AlertText = al.getText();
		System.out.println(AlertText);
		al.accept();
//		chrome.close(); 
		}
	}
