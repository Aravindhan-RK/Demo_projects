package Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class opennew_Accountclass {
	WebDriver Browser;
	public  opennew_Accountclass(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void New_Account() {
		WebElement Open =  Browser.findElement(By.xpath("//a[text()='Open New Account']"));
	   	Open.click();
	}
}
