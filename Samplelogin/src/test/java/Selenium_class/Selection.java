package Selenium_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Selection {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager .chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14660885255600184287&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9061891&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		Thread.sleep(3000);	
		WebElement search = driver.findElement(By.id("searchDropdownBox"));
		search.click();
		Thread.sleep(3000);
		Select opt_select = new Select(search);
		Thread.sleep(2000);
		opt_select.selectByVisibleText("Baby");
		Thread.sleep(2000);
		//opt_select.selectByIndex(8);
		
		search.click();
		Thread.sleep(3000);
		search.submit();
		
	}

}
