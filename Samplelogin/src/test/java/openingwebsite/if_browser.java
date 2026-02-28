package openingwebsite;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class if_browser {
	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();
		 driver.get("https://www.edge.com/");
		 
		 String url=driver.getCurrentUrl();
		 String url2 =("https://www.edge.com/");
		 System.out.println(url);
		if(url.equals(url2)){
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
	}
}

 