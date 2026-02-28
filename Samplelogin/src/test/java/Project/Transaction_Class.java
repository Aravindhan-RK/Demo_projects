package Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Transaction_Class {
	WebDriver Browser;
	public Transaction_Class(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void Transaction() throws InterruptedException {
	
	//Transaction History	
		Thread.sleep(3000);
		WebElement history = Browser.findElement(By.xpath("(//li)[14])"));
		history.click();
		WebElement Transfer_Date = Browser.findElement(By.cssSelector("input[id='transactionId']']"));
		Transfer_Date.sendKeys("11-06-2025");
		WebElement Find_Transfer = Browser.findElement(By.id("findByDate"));
		Find_Transfer.click();
		//Enter the range
//		WebElement Transfer_Date = Browser.findElement(By.cssSelector("input[id='transactionDate']"));
//		Transfer_Date.sendKeys("10-29-2025");
//		WebElement Transfer_Range = Browser.findElement(By.cssSelector("input[id='fromDate']"));
//		Transfer_Range.sendKeys("10-29-2025");

	}
}
