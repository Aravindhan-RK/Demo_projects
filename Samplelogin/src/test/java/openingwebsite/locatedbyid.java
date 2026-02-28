package openingwebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class locatedbyid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://academybugs.com/contact-us-form/");
		//to find the element by id and store referance of that element
		WebElement fname= driver.findElement(By.id("first_name"));
		//to type the content into the textbox element
		WebElement lname= driver.findElement(By.name("last_name"));
		fname.sendKeys("raja");
		String firstname = fname.getText();
		System.out.println("first name:"+firstname);
		lname.sendKeys("ram");
		//driver.close();
	}

}
