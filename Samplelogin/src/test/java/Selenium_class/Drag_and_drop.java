package Selenium_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Drag_and_drop {
	public static void main(String[] args) throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("");
	WebElement drag=driver.findElement(By.id("searchDropdownBox"));
	drag.click();
	WebElement drop=driver.findElement(By.id("searchDropdownBox"));
	drop.click();
	Actions actions = new Actions(driver);
	actions.dragAndDrop(drag, drop).perform();
	}
}
