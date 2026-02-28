package redbus_auto;
	import org.openqa.selenium.*;
	import org.openqa.selenium.support.ui.*;

	import java.time.Duration;

	public class SearchResultsPage {

	    private WebDriver driver;
	    private WebDriverWait wait;

	    private By resultsList = By.cssSelector(".bus-items");
	    private By firstViewSeats = By.xpath("(//div[contains(@class,'bus-item')]//div[contains(text(),'View Seats')])[1]");

	    public SearchResultsPage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	    public void waitForResults() {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(resultsList));
	    }

	    public void clickViewSeats() {
	        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(firstViewSeats));
	        btn.click();
	    }

	    public void selectFirstSeat() {
	        // Seats are inside an iframe sometimes, but usually inside the DOM
	        WebElement seat = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//div[contains(@class,'seat') and contains(@class,'available')])[1]")
	        ));
	        seat.click();
	    }
	}

