package RedBus;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class toclass {
	
	WebDriver Browser;
	 String tocity;
	 WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(2));
	public toclass(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void enterTo(String tocity) throws InterruptedException {
		 this.tocity =tocity;//		 Actions action = new Actions(Browser);
		 try {
	     WebElement to = Browser.findElement(By.xpath("(//div[@class=\"srcDestWrapper___e67e69\"])[2]"));
	     to.click();
	     Thread.sleep(500);
	     WebElement to1 = Browser.switchTo().activeElement();
	        to1.sendKeys(tocity);
	        Thread.sleep(1000);
	        to1.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);//action.moveToElement(to).sendKeys(tocity,Keys.ARROW_DOWN, Keys.ENTER).perform();
		 
		 }catch(Exception e){
			e.printStackTrace();	
		 }
	}
}
