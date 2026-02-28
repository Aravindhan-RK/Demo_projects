package workout;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class windowhandeling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.netflix.com/browse");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		String text = driver.getWindowHandle();
		System.out.println("windowtext:"+text);
	}

}
