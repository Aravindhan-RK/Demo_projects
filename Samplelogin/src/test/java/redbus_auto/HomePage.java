package redbus_auto;

	import org.openqa.selenium.*;
	import org.openqa.selenium.support.ui.*;

	import java.time.Duration;

	public class HomePage {

	    private WebDriver driver;
	    private WebDriverWait wait;

	    private By from = By.xpath("//div[text()=\"From\"]");
	    private By to = By.xpath("//div[text()=\"To\"]");
	    private By onwardDate = By.xpath("//div[@aria-label='Thursday, November 27, 2025, selected']");
	    private By searchBtn = By.xpath("//button[@aria-label=\"Search buses\"]");

	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    public void open() {
	        driver.get("https://www.redbus.in/");
	    }

	    public void enterFrom(String city) {
	        WebElement fromInput = wait.until(ExpectedConditions.elementToBeClickable(from));
	        fromInput.clear();
	        fromInput.sendKeys(city);

	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//ul[@class='autoFill']//li[1]"))
	        ).click();
	    }

	    public void enterTo(String city) {
	        WebElement toInput = wait.until(ExpectedConditions.elementToBeClickable(to));
	        toInput.clear();
	        toInput.sendKeys(city);

	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//ul[@class='autoFill']//li[1]"))
	        ).click();
	    }

	    public void selectDate() {
	        driver.findElement(onwardDate).click();

	        // Pick tomorrow's date
	        WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//table[contains(@class,'rb-monthTable')]//td[not(contains(@class,'past'))])[1]")));
	        date.click();
	    }

	    public void clickSearch() {
	        driver.findElement(searchBtn).click();
	    }
	}

