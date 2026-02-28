package openingwebsite;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_Dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Url = "https://vinothqaacademy.com/drop-down/";
		WebDriver chrome = new ChromeDriver();
		chrome .manage().window().maximize();
		chrome.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		chrome.get(Url);
		WebElement element = chrome.findElement(By.xpath("//span[text()=\"Choose an Account\"]"));
		element.click();
		WebElement option = chrome.findElement(By.xpath("//li[text()=\"8400023 Bal - $2,100.35\"]"));
		option.click();
		
	}

}
