package openingwebsite;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class Wait_Task {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver browser = new ChromeDriver();
		browser.manage().window().maximize();
		browser.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			browser.get("https://cosmocode.io/automation-practice-handling-waits/");
			browser.findElement(By.xpath("//a[text()='Click me to enable the below button']")).click();
			browser.findElement(By.id("submit")).click();
			System.out.println("hello");
		}catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			//browser.quit();
		}
	}

}
