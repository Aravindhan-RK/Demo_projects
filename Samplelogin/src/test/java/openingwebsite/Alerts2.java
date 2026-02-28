package openingwebsite;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver chrome = new ChromeDriver();
		chrome.get("https://demo.automationtesting.in/Alerts.html");
		WebElement link = chrome.findElement(By.xpath("//a[@href='#CancelTab']"));
		link .click();
		WebElement button = chrome.findElement(By.className("btn-primary"));
		button.click();
		Alert al = chrome.switchTo().alert();
		String AlertText = al.getText();
		System.out.println(AlertText);
		al.dismiss();
		chrome.close(); 
	}

}
