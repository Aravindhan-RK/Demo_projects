package redbus_pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BusBookingPage {
	 WebDriver driver;
	 private WebDriverWait wait;

	   public BusBookingPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	   public void Timeing() {
	        WebElement depatucher = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='container___a0f2af primary___65e13a withoutSubtitle___5e7ee1 filterTitle___6387d1'])[1]")));
	        depatucher.click();

	        WebElement morning = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[13]")));
	        morning.click();

	        WebElement afternoon = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[14]")));
	        afternoon.click();

	        WebElement evening = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[15]")));
	        evening.click();

	        WebElement night = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[16]")));
	        night.click();
	    }

	   public void features() {
		   
		   WebElement busFeature = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//div[@class='container___a0f2af primary___65e13a withoutSubtitle___5e7ee1 filterTitle___6387d1'])[5]")));
		   busFeature.click();      

		   WebElement tracking = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[1]")));
		   tracking.click();

		   WebElement highRated = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[2]")));
		   highRated.click();

		   WebElement deals = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[3]")));
    		   deals.click();
			}

	    public void bus_type() {
	        WebElement bustype = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@class='container___a0f2af primary___65e13a withoutSubtitle___5e7ee1 filterTitle___6387d1'])[3]")));
	        bustype.click();

	        WebElement ac = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[17]")));
	        ac.click();

	        WebElement nonAc = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[18]")));
	        nonAc.click();

	        WebElement seater = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[19]")));
	        seater.click();

	        WebElement sleeper = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[20]")));
	        sleeper.click();

	        WebElement volvo = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[@role='checkbox'])[21]")));
	        volvo.click();
	    }
	    public void bus(String stateName) {
	        WebElement bus3 = wait.until(ExpectedConditions.elementToBeClickable(By.id("28692711")));
	        bus3.click();

	        WebElement seatno = wait.until(ExpectedConditions.elementToBeClickable(By.id("U10")));
	        seatno.click();
	        
	        WebElement boording_Droping = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Select boarding & dropping points']")));
	        boording_Droping.click();
	        
	        WebElement boording = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-id='0'])[1]")));
	        boording.click();
	       
	        	WebElement Droping = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-id='5'])[2]")));
	    	    Droping.click();
	    	    
	    		
	    }
	
}
