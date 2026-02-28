package redbus_pageobject;
 

	import org.junit.AfterClass;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;
	import redbus_pageobject.Homepage;
	public class Executer {
	    WebDriver driver;
	    String actualTitle1,actualTitle2,actualTitle3;
	    @BeforeClass
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.redbus.in/");
	    }
  
	    @Test(priority = 1)
	    public void testBookingFlow() throws InterruptedException {
	    	actualTitle1=driver.getTitle();
	    	System.out.println(actualTitle1);
	    String expectedTitle1 ="Bus Booking Online and Train Tickets at Lowest Price - redBus";
	    Assert.assertEquals(actualTitle1, expectedTitle1, "Page title does not match!");
	   
	    Homepage home = new Homepage(driver);
	    home.enterFrom("Chennai");
	    home.enterTo("Bangalore");
	    
	    calenderPage calendar = new calenderPage(driver);
	    calendar.selectDate();


	    }
	    @Test(priority = 2)
	    public void buspage(){
	    	actualTitle2 = driver.getTitle();
//	    	String expectedTitle2 ="Chennai to Bangalore Bus - Book from 244 Buses, Get Up To 500 Off - Dec, 2025";
//		Assert.assertEquals(actualTitle2, expectedTitle2, "Page title does not match!");
	    
		BusBookingPage booking = new BusBookingPage(driver);
	    booking.Timeing();
	    booking.bus_type();
	    booking.features();
	    booking.bus("Tamil Nadu");
	     
	    }

		@Test(priority = 3)
	    public void passengers()
	    {
	    	PassengerDetiles passenger = new PassengerDetiles(driver);
	    	passenger.passengerpage();
	    
	    }

	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
}
