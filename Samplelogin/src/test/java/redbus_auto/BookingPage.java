package redbus_auto;
	import org.openqa.selenium.*;
	import org.openqa.selenium.support.ui.*;

	import java.time.Duration;

	public class BookingPage {

	    private WebDriver driver;
	    private WebDriverWait wait;

	    private By passengerName = By.xpath("//input[contains(@id,'name')]");
	    private By passengerAge = By.xpath("//input[contains(@id,'age')]");
	    private By genderMale = By.xpath("//label[contains(text(),'Male')]");
	    private By mobile = By.xpath("//input[contains(@id,'mobile')]");
	    private By continueBtn = By.xpath("//button[contains(text(),'Continue')]");

	    public BookingPage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    public void fillPassengerDetails() {
	        driver.findElement(passengerName).sendKeys("Aravindhan");
	        driver.findElement(passengerAge).sendKeys("30");
	        driver.findElement(genderMale).click();
	        driver.findElement(mobile).sendKeys("9999999999");
	    }

	    public void clickContinue() {
	        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
	        btn.click();
	    }
	}
