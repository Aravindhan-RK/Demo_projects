package RedBus;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class homepage {
	WebDriver Browser;
	 String fromlocation;
	WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(2));
	public homepage(WebDriver Browser) {
		this.Browser = Browser;
	}

	public void enterFrom(String fromlocation) throws InterruptedException {
		this.fromlocation = fromlocation;
		Actions action = new Actions(Browser);
		try {
			 WebElement from = Browser.findElement(By.xpath("(//div[@class=\"srcDestWrapper___e67e69\"])[1]"));
	         from.click();
	         Thread.sleep(5000);
	        WebElement from1 = Browser.switchTo().activeElement();
	        from1.sendKeys(fromlocation);
	        Thread.sleep(4000);
	        from1.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
//    action.moveToElement(from)
//    .sendKeys(fromlocation)
//    .sendKeys(Keys.ARROW_DOWN)
//    .sendKeys( Keys.ENTER).perform();         
//WebElement input = Browser.switchTo().activeElement();           
//WebElement from = Browser.findElement(By.xpath("//div[text()=\"From\"]"));
//from.click();
//WebElement from = (WebElement) js.executeScript("return document.activeElement;");
//js.executeScript("var event = new KeyboardEvent('keydown', { key: 'ArrowDown', keyCode: 40, bubbles: true }); arguments[0].dispatchEvent(event);", from);
//action.moveToElement(from1).sendKeys(city,Keys.ARROW_DOWN, Keys.ENTER).perform();
//WebElement from1 = Browser.switchTo().activeElement();
//from1.sendKeys(city).sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

//	To
//       wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,\"searchSuggestionWrapper\")]")));
//       from.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
//	public void enterTo(String tocity) throws InterruptedException {
//		
//		 this.tocity =tocity;
//		 try {
//	     WebElement to = Browser.findElement(By.xpath("//div[text()=\"To\"]"));
//	     to.click();
//	     Thread.sleep(3000);
//	     WebElement to_in = Browser.switchTo().activeElement();
//	     to_in.sendKeys(tocity);
//	     Thread.sleep(3000);
//	     to_in.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
//		 }catch(Exception e){
//
//			e.printStackTrace();
//			
//		 }
//	}
     

