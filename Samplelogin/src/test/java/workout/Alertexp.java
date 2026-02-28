package workout;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alertexp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick=\"jsAlert()\"]")).click();
		Alert js = driver.switchTo().alert();
		String text = js.getText();
		System.out.println(text);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]")).click();
		Alert js1 = driver.switchTo().alert();
		String text1=js1.getText();
		System.out.println(text1);
		Thread.sleep(3000);
		js1.accept();
		driver.findElement(By.xpath("//button[@onclick=\"jsPrompt()\"]")).click();
		Alert js2 = driver.switchTo().alert();
		String text2= js2.getText();
		Thread.sleep(4000);
		js2.sendKeys("hi hello");
		Thread.sleep(4000);
		js2.accept();
		
	}

}
