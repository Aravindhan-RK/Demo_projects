package Project;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Transfer_Class {
	
	WebDriver Browser;
	public Transfer_Class(WebDriver Browser) {
		this.Browser = Browser;
	}
	 
		public void Transfer_Amount()throws IOException, InterruptedException {
		//Transfer amount one account to another
		Thread.sleep(3000);
		WebElement Transfer_icon = Browser.findElement(By.xpath("(//li)[12])"));
		Transfer_icon.click();
		Browser.findElement(By.id("amount")).sendKeys("250");//$Amount,Enter the Amount.
		//WebElement From_Account = Browser.findElement(By.id("fromAccountId"));
//		Select option1 = new Select(From_Account);
//		option1.selectByIndex(1);
		//WebElement To_Account = Browser.findElement(By.id("toAccountId"));
//		Select option = new Select(To_Account);        
//		option.selectByIndex(1);
		WebElement Transfer = Browser.findElement(By.cssSelector("//input[@value='Transfer']"));
		Transfer.click();
//		String Fail_path = "C:\\Users\\Hp\\eclipse-workspace\\Samplelogin\\src\\test\\java\\Project\\Project_screeshort\\Transfer_Balance.png";
//		WebElement Transfer_msg= Browser.findElement(By.id("showResult"));
//		File src1 = Transfer_msg.getScreenshotAs(OutputType.FILE);
//		File dest1 = new File(Fail_path);
//		FileUtils.copyFile(src1, dest1);
	}
}
