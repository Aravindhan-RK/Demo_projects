package e_commersweb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Myaddress_page {
	WebDriver Browser;
	public Myaddress_page(WebDriver Browser) {
		this.Browser = Browser;
	}
	public void myaddress() {
		WebElement myad = Browser.findElement(By.tagName("a[title=\"Add my first address\"]"));
		myad.click();
		WebElement First_name = Browser.findElement(By.name("firstname"));
		First_name.sendKeys("Raja");
		WebElement Last_name = Browser.findElement(By.name("lastname"));
		Last_name.sendKeys("Ram");
		WebElement Company = Browser.findElement(By.name("company"));
		Company.sendKeys("xxx");
		WebElement Address = Browser.findElement(By.name("address1"));
		Address.sendKeys("ashok nagar");
		WebElement Address2 = Browser.findElement(By.name("address2"));
		Address2.sendKeys("ashok nagar\"");
		WebElement City = Browser.findElement(By.name("city"));
		City.sendKeys("chennai");
		WebElement State = Browser.findElement(By.id("id_state"));
		Select option1 = new Select(State);
		option1.selectByIndex(6);
		WebElement Zipcode = Browser.findElement(By.name("postcode"));
		Zipcode.sendKeys("600083");
		WebElement Country = Browser.findElement(By.id("id_country"));
		Select option2 = new Select(Country);
		option2.selectByIndex(0);
		WebElement Home_phone = Browser.findElement(By.name("postcode"));
		Home_phone.sendKeys("8767543423");
		WebElement Mobial_no = Browser.findElement(By.name("postcode"));
		Mobial_no.sendKeys("8767543423");
		WebElement Additional_information = Browser.findElement(By.name("postcode"));
		Additional_information.sendKeys("yyyyyy");
		WebElement Address_title = Browser.findElement(By.id("alias"));
		Address_title.sendKeys("RRaddress");
	}
}
