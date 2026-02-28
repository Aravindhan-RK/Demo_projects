package e_commersweb;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Project.Register_Web;

public class Excuter_File {
	 //WebDriver Browser;
	 WebDriver Browser = new ChromeDriver();
	@BeforeClass
	public void getlink() throws IOException {
		Browser.get("http://www.automationpractice.pl/index.php");
	}
//	@Test(groups={"regression","sanity"})
//	public void Registeration() throws IOException, InterruptedException {
//		Register_page Register= new Register_page(Browser);
//		Register.Registers("male","Raja","ram","raja1234");
//	}
	@Test (groups="smoke")
	public void Registread_Account() {
		Already_Registred Already_obj = new Already_Registred(Browser);
		Already_obj.Already_registred("Rajaram123@gmail.com","raja1234"); 
	}
	@Test
	public void MYaddress() {
		Myaddress_page address = new Myaddress_page(Browser);
		address.myaddress();
	}
	
//	@Test(groups="smoke")
//	public void login_p() {
//		login_page login_object = new login_page(Browser);
//		login_object.login();
//	}
	
}