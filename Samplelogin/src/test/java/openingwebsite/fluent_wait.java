package openingwebsite;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class fluent_wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		@SuppressWarnings({"rawtypes","unchacked"})
		WebDriver browser = new ChromeDriver();
		browser.manage().window().maximize();
		FluentWait wait = new FluentWait(browser);
	
		try {
			browser.get("https://www.hyrtutorials.com/p/waits-demo.htm");
			browser.findElement(By.id("btn2")).click();
			wait.withTimeout(Duration.ofSeconds(10));
			wait.pollingEvery(Duration.ofSeconds(5));
			WebElement text = (WebElement) wait.until(ExpectedConditions.elementToBeClickable(By.id("txt2")));
			text.sendKeys("hello");
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			browser.quit();
		}
	}

}
