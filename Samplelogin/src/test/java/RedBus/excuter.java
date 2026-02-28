package RedBus;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import gherkin.lexer.He;

public class excuter {
	 WebDriver Browser = new ChromeDriver();
		@BeforeClass
		public void getlink() throws IOException {
			Browser.get("https://www.redbus.in/");
			Browser.manage().window().maximize();
		}
		@Test 
		public void homepage() throws InterruptedException {
			homepage ob = new homepage(Browser);
			ob.enterFrom("Chennai");			
		}
		@Test
		public void tofile() throws InterruptedException {
			toclass obj= new toclass(Browser);
			obj.enterTo("Banglore");
		}
		@Test
		public void calendarpage() throws InterruptedException {
			calendarclass cob = new calendarclass(Browser);
			cob.calender();
		}
//		public void bookingpage() {
//			Bus_booking bus = new Bus_booking(Browser);
//			bus.booking();
//		}
//		@AfterClass
//		public void Exit() {
//			
//		}
}
