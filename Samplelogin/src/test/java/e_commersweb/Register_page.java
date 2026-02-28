package e_commersweb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Register_page {
 WebDriver Browser;
 public Register_page(WebDriver Browser) {
	 this.Browser = Browser;
 }
 public void Registers(String Gender,String f_Name,String l_Name,String Password) throws InterruptedException {
	 Browser.manage().window().maximize();
	 WebElement sigin = Browser.findElement(By.className("login"));
	 sigin.click();
	 WebElement account_creat = Browser.findElement(By.id("email_create"));
	 account_creat.sendKeys("Rajaram123@gmail.com");
	 WebElement acccount_Button = Browser.findElement(By.id("SubmitCreate"));
	 acccount_Button.click();
//	 if(Gender.equals("male")) {
//	 WebElement mr = Browser.findElement(By.id("id_gender1"));
//	 mr.click();
//	 }
//	 else {
//	 WebElement mrs = Browser.findElement(By.id("uniform-id_gender2"));
//	 mrs.click();
//	 }
	 Thread.sleep(3000);
	 WebElement First_name = Browser.findElement(By.id("customer_firstname"));
	 First_name.sendKeys(f_Name);
	 WebElement Last_name = Browser.findElement(By.id("customer_lastname"));
	 Last_name.sendKeys(l_Name);
	 WebElement password  = Browser.findElement(By.id("passwd"));
	 password.sendKeys(Password);
	 WebElement B_Date = Browser.findElement(By.id("days"));
	 Select option1 = new Select(B_Date);
	 option1.selectByIndex(1);
	 WebElement B_Month = Browser.findElement(By.id("months"));
	 Select option2 = new Select(B_Month);
	 option2.selectByIndex(4);
	 WebElement B_Year = Browser.findElement(By.id("years"));
	 Select option3 = new Select(B_Year);
	 option3.selectByIndex(5);
	 WebElement register_button = Browser.findElement(By.name("submitAccount"));
	 register_button.click();
 }
 
}
