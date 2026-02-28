package openingwebsite;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver chrome = new ChromeDriver();
		chrome.get("https://demo.automationtesting.in/Alerts.html");
		WebElement link = chrome.findElement(By.xpath("//a[@href='#Textbox']"));
		link .click();
		WebElement button = chrome.findElement(By.className("btn-info"));
		button.click();
		Alert al = chrome.switchTo().alert();
		al.sendKeys("hello Ram");
		al.accept();
		WebElement txt = chrome.findElement(By.id("demo1"));
		System.out.println(txt.getText());
		chrome.close(); 
	}

}
