package Selenium_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Facebook_login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/?stype=lo&flo=1&deoia=1&jlou=AfgILuDJZYwkRCFzgxonl5eyQhkYabw_K8KhonKCpH-Jz3g7KeOcqrMyO8meG41oXVKmmN_3cY-bnNr4AMRVDli-Ae79UzpyPqezAOsZMl3ZhQ&smuh=34055&lh=AdAsvFbtrN2Ibspc1ss");
		Thread.sleep(3000);
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("");
		Thread.sleep(3000);
		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys("");
		Thread.sleep(3000);
		WebElement log_button = driver.findElement(By.name("login"));
		log_button.click();
		
	}

}
