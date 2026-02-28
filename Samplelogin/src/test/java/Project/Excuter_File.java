package Project;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Excuter_File {
	 //WebDriver Browser;
	 WebDriver Browser = new ChromeDriver();
	@BeforeClass
	public void getlink() throws IOException {
		Browser.get("https://parabank.parasoft.com/parabank/register.htm");
	}
	@Test
	public void Registeration() throws IOException {
		Register_Web Register_page= new Register_Web(Browser);
		Register_page.Register("Selva1","Selva2000","Selva2000");
	}
	@Test
	public void login() throws IOException{
		Login_page login= new Login_page(Browser);
		login.login_user("Selva1","Selva2000");
	}

	@Test()
	public void Blance_Ch() throws IOException, InterruptedException {
		Balance_Class cheack = new Balance_Class(Browser);//While creating the object it is auto maticaly call the method
		cheack.Blance();
	}
	@Test
	public void Transfer_amo() throws IOException, InterruptedException {
		Browser.get("https://parabank.parasoft.com/parabank/overview.htm");
		Transfer_Class Transfer = new Transfer_Class(Browser);
		Transfer.Transfer_Amount();
	    }
	@Test
	public void Transaction_H() throws InterruptedException {
		Transaction_Class History = new Transaction_Class(Browser);
		History.Transaction();
	}
//	@AfterClass
//	public void close_web() {
//		 Browser.close();
//	} 
}

//@Test
//public void New_Account() {
//	opennew_Accountclass New_ac = new opennew_Accountclass(Browser);
//}
