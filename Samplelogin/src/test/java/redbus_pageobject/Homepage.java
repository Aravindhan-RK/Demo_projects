package redbus_pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage{

	WebDriver Browser;
    
    public Homepage(WebDriver Browser) {
        this.Browser = Browser;
    }
    
    public void enterFrom(String fromLocation) throws InterruptedException {
//    	WebElement from = wait.until(ExpectedConditions.elementToBeClickable(fromField));
//        from.sendKeys(fromLocation);
//        from.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

       WebElement from = Browser.findElement(By.xpath("(//div[@class='srcDestWrapper___fe1a27 '])[1]"));
       from.click();
       Thread.sleep(1000);
       WebElement from1 = Browser.switchTo().activeElement();
       from1.sendKeys(fromLocation);
       Thread.sleep(1000);
       from1.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
    }
    public void enterTo(String toLocation) throws InterruptedException {
//    	 WebElement to = wait.until(ExpectedConditions.elementToBeClickable(toField));
//         to.sendKeys(toLocation);
//         to.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

	     WebElement to = Browser.findElement(By.xpath("(//div[@class=\"placeHolderContainer___2ddc39\"])[2]"));
	     to.click();
	     Thread.sleep(500);
	     WebElement to1 = Browser.switchTo().activeElement();
	     to1.sendKeys(toLocation);
	     Thread.sleep(1000);
	     to1.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
    }
}