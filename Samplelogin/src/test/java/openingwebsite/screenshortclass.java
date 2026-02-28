package openingwebsite;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class screenshortclass {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String url="https://www.saucedemo.com/";
		String screenshort_url_path ="C:\\Users\\Hp\\eclipse-workspace\\Samplelogin\\ScreenShorts\\errorsmgs.png";
		WebDriver chrome = new ChromeDriver();
		chrome.get(url);
		WebElement user = chrome.findElement(By.id("user-name"));
		Actions action = new Actions(chrome);
		// in this entering the username in caps letter;
		action.keyDown(Keys.SHIFT).sendKeys(user,"standard_user")
		      .keyUp(Keys.SHIFT).build().perform();
		//in this we don't want to find elements in html it automaticaly go to next tab
		action.sendKeys(Keys.TAB,"secret_sauce").perform();
		action.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();
		//TakesScreenshot screen = (TakesScreenshot) chrome;
//		File src = screen.getScreenshotAs(OutputType.FILE);
//		File dest = new File(screenshort_url_path );
//		FileUtils.copyFile(src, dest);
		WebElement errorMsg = chrome.findElement(By.className("error-message-container"));
		//it will take screenshort error msg alone
		File src = errorMsg.getScreenshotAs(OutputType.FILE);
		File dest = new File(screenshort_url_path );
		FileUtils.copyFile(src, dest);
	}

}
