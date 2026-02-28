package redbus_pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PassengerDetiles  {
	WebDriver driver;
	private WebDriverWait wait;
	public PassengerDetiles(WebDriver driver) {
		 this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void passengerpage() {
		WebElement Phone_no = wait.until(ExpectedConditions.elementToBeClickable(By.name("Phone *")));
		Phone_no.sendKeys("6379539505");

		WebElement State_Of_Residence_click = wait.until(ExpectedConditions.elementToBeClickable(By.className("inputContainer___31247b")));
		State_Of_Residence_click.click();
		
		WebElement tamil_nadu_option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@role=\"radio\"])[10]")));
		tamil_nadu_option.click();
			    		
		WebElement pasanger_name = driver.findElement(By.xpath("(//input[@class=\"input___4a55e6 \"])[2]"));
		pasanger_name.sendKeys("george");
    	
		WebElement pasanger_age = driver.findElement(By.name("1_1"));
		pasanger_age.sendKeys("45");
    	
		WebElement male = driver.findElement(By.xpath("(//div[@aria-label=\"Male\"])"));
		male.click();
    	
//    	WebElement female = driver.findElement(By.xpath("(//div[@aria-describedby='0_2_error'])[2]"));
//    	female.click();
    			
    		WebElement redbus_assurance = driver.findElement(By.id("insuranceConfirmText"));
    		redbus_assurance.click();
   
    		WebElement Don_t_Add_redbus_assurance = driver.findElement(By.id("insuranceRejectText"));
    		Don_t_Add_redbus_assurance.click();
    	
//    	WebElement i_have_GST_Number = driver.findElement(By.xpath("(//div[@aria-label='I have a GST number Optional'])"));
//    	i_have_GST_Number.click();
    	
    		WebElement continue_Booking = driver.findElement(By.xpath("(//button[@aria-label='Continue booking'])"));
    		continue_Booking .click();
	}
	
}
