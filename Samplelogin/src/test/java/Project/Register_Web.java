package Project;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Register_Web {
	
	WebDriver Browser;
	public Register_Web( WebDriver Browser) {
		this.Browser=Browser;
	}
	public void Register(String Reg_username,String Reg_password,String Reg_confirmpass) throws IOException {
		Browser.manage().window().maximize();
		Browser.get("https://parabank.parasoft.com/parabank/register.htm");	
		WebElement First_Name = Browser.findElement(By.id("customer.firstName"));
		First_Name.sendKeys("Selva");
		WebElement Last_Name = Browser.findElement(By.id("customer.lastName"));
		Last_Name.sendKeys("Kumar");
		WebElement Address = Browser. findElement(By.id("customer.address.street"));
		Address.sendKeys("jafarkhan pet,AshokNagar");
		Browser.findElement(By.id("customer.address.city")).sendKeys("Chennai");//CITY
		Browser.findElement(By.id("customer.address.state")).sendKeys("TamilNadu");//STATE
		Browser.findElement(By.id("customer.address.zipCode")).sendKeys("600083");//ZIPCODE
		Browser.findElement(By.id("customer.phoneNumber")).sendKeys("9723454363");
		Browser.findElement(By.id("customer.ssn")).sendKeys("234567");//SNN
		WebElement User_Name = Browser.findElement(By.id("customer.username"));
		User_Name.sendKeys(Reg_username);
		WebElement Passward = Browser.findElement(By.id("customer.password"));
		Passward.sendKeys(Reg_password);
		Browser.findElement(By.id("repeatedPassword")).sendKeys(Reg_confirmpass);//Confirm_passward
		WebElement Register = Browser.findElement(By.cssSelector("input[value=\"Register\"]"));
		Register.click();
		String screenshort_url_path = "C:\\Users\\Hp\\eclipse-workspace\\Samplelogin\\src\\test\\java\\Project\\Project_screeshort\\Register.png";
		WebElement Welcome_msg = Browser.findElement(By.id("rightPanel"));
		File src = Welcome_msg.getScreenshotAs(OutputType.FILE);
		File dest = new File(screenshort_url_path );
		FileUtils.copyFile(src, dest);
	//log out:
	    WebElement logout = Browser.findElement(By.xpath("//a[text()=\"Log Out\"]"));
	    logout.click();
		}
	}  
