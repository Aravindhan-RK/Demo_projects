package RedBus;

import java.time.Duration;
import java.util.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class calendarclass {
	WebDriver Browser;
	WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(2));
	public calendarclass(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void calender() throws InterruptedException {
//		 Actions action = new Actions(Browser);
//		WebElement calenders = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dateHolder___13e0d6")));
//		calenders.click();
//		WebElement Date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("[aria-label=\"Thursday, December 11, 2025, selected\"]")));
//		Date.click();
//	    WebElement today_button = Browser.findElement(By.xpath("//button[contains(@aria-label,\"Search for Today\")]"));
//	    today_button .click();
	    WebElement tomorrow_button = Browser.findElement(By.xpath("//button[contains(@aria-label,\"Search for Tomorrow\")]"));
	    tomorrow_button.click();
	    Thread.sleep(5000);
	    WebElement search_button = Browser.findElement(By.xpath("(//div//button)[3]"));
	    search_button.click();
	}
}
