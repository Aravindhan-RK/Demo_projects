package RedBus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Bus_booking {
	WebDriver Browser;
 public Bus_booking(WebDriver Browser) {
	 
 }
 public void Timeing() {
	 WebElement depatucher = Browser.findElement(By.xpath("(//div[@class=\"container___a0f2af primary___65e13a withoutSubtitle___5e7ee1 filterTitle___6387d1\"])[1]"));
	 depatucher .click();
	 WebElement Morning = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength2___c5e25b hasMetaInfo___cc0477\"])[1]"));
	 Morning.click();
	 WebElement Afternoon = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength2___c5e25b hasMetaInfo___cc0477\"])[2]"));
	 Afternoon.click();
	 WebElement Evening = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength2___c5e25b hasMetaInfo___cc0477\"])[3]"));
	 Evening.click();
	 WebElement Night = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength2___c5e25b hasMetaInfo___cc0477\"])[4]"));
	 Night.click();	 
 }
 public void bus_type() {
	 WebElement bustype = Browser.findElement(By.xpath("(//div[@class=\"container___a0f2af primary___65e13a withoutSubtitle___5e7ee1 filterTitle___6387d1\"])[3]"));
	 bustype.click();
	 WebElement Ac = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[1]"));
	 Ac.click();
	 WebElement NonAc = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[2]"));
	 NonAc.click();
	 WebElement Seater = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[3]"));
	 Seater.click();
	 WebElement Sleeper = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[4]"));
	 Sleeper.click();
	 WebElement Volvo = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[5]"));
	 Volvo.click();
 }
 public void seat() {
	 WebElement Bordingplace = Browser.findElement(By.xpath("(//div[@class=\"container___a0f2af primary___65e13a withoutSubtitle___5e7ee1 filterTitle___6387d1\"])[4]"));
	 Bordingplace.click();
	 WebElement seatselection = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[6]"));
	 seatselection.click();
 }
 public void features() {
	 WebElement Busfeature = Browser.findElement(By.xpath("(//div[@class=\"container___a0f2af primary___65e13a withoutSubtitle___5e7ee1 filterTitle___6387d1\"])[5]"));
	 Busfeature.click();
	 WebElement tracking = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[7]"));
	 tracking.click();
	 WebElement highrated = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[8]"));
	 highrated.click();
	 WebElement deals = Browser.findElement(By.xpath("(//div[@class=\"listItem___c4ae31 lineLength1___3f5d70 hasMetaInfo___cc0477\"])[9]"));
	 deals.click();
 }
 public void bus() {
	 WebElement bus3 = Browser.findElement(By.xpath("(//li[@class=\"tupleWrapper___da903c undefined animate__ind-search-styles-module-scss-PfFt3    \"])[3]"));
	 bus3.click();
	 WebElement seatno = Browser.findElement(By.id("[id=\"U17\"]"));
	 seatno.click();
 }
 }