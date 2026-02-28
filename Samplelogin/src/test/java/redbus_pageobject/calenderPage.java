package redbus_pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class calenderPage {
	 WebDriver driver;

//	    private By datePicker = By.id("onward_cal");

	    public calenderPage(WebDriver driver) {
	        this.driver = driver;
//	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    public void selectDate() throws InterruptedException {

	    	WebElement calender_button = driver.findElement(By.xpath("(//div[@role='button'])[2]"));
	    	calender_button.click();
	    	Thread.sleep(1000);

//	    	WebElement nextMonth = driver.findElement(By.xpath("(//i[@role='button'])[2]"));
//	    	nextMonth.click();
//	    	Thread.sleep(1000);

	    	WebElement dateSelection = driver.findElement(By.xpath("(//div[@role='button'])[23]"));
	    	dateSelection.click();
	    	
		Thread.sleep(5000);
	    	WebElement search_button = driver.findElement(By.xpath("(//div//button)[4]"));
	    	search_button.click();
	
//		    WebElement today_button = driver.findElement(By.xpath("//button[contains(@aria-label,\"Search for Today\")]"));
//		    today_button .click();
//		    WebElement tomorrow_button = driver.findElement(By.xpath("//button[contains(@aria-label,\"Search for Tomorrow\")]"));
//		    tomorrow_button.click();



		}
	}
	    