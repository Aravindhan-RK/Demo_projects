package Selenium_class;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class aleartmg {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/Alert");
		Thread.sleep(4000);
		driver.findElement(By.id("accept")).click();
		Alert alert =driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);
		Thread.sleep(4000);
		driver.findElement(By.id("confirm")).click();
		Alert alert1 =driver.switchTo().alert();
		String text1 = alert1.getText();
		System.out.println(text1);
		Thread.sleep(4000);
		alert1.dismiss();
		Thread.sleep(4000);
		driver.findElement(By.id("prompt")).click();
		Alert alert2 =driver.switchTo().alert();
		String text2 = alert2.getText();
		Thread.sleep(4000);
		alert2.sendKeys("abc");
		Thread.sleep(4000);
		alert2.accept();
	}

}
