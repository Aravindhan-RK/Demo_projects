package Project;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Balance_Class {
	WebDriver Browser;
	public  Balance_Class(WebDriver Browser) {
		this.Browser = Browser;
	}
		public void Blance()throws IOException, InterruptedException {
		
	    //Account Balance overview
		Thread.sleep(3000);
		WebElement Balance = Browser.findElement(By.xpath("//a[text()=\"Accounts Overview\"]"));
		Balance.click();
		String Account_screenshor = "C:\\Users\\Hp\\eclipse-workspace\\Samplelogin\\src\\test\\java\\Project\\Project_screeshort\\Account_Balance.png";
		WebElement Account_balance= Browser.findElement(By.id("showOverview"));
		File src = Account_balance.getScreenshotAs(OutputType.FILE);
		File dest = new File(Account_screenshor );
		FileUtils.copyFile(src, dest);
	    
    }
}
