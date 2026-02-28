package openingwebsite;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class explicate_wait {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver browser = new ChromeDriver();
		browser.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(browser,Duration.ofSeconds(10));
		try {
			browser.get("https://www.hyrtutorials.com/p/waits-demo.htm");
			browser.findElement(By.id("btnl")).click();
			WebElement text = wait.until(ExpectedConditions.elementToBeClickable(By.id("txt2")));
			text.sendKeys("hello");
			}catch(Exception e) {
				e.printStackTrace();
			}
			finally {
				browser.quit();
			}
	}
}
