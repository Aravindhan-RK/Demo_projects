package Selenium_class;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class Remortweb {
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		Capabilities capabilities =((RemoteWebDriver)driver).getCapabilities();
		System.out.println(capabilities.getBrowserName());
		System.out.println(capabilities.getBrowserVersion());
		System.getProperties().list(System.out);
		System.out.println("os name"+System.getProperty("Os.name"));
		System.out.println("Username"+System.getProperty("User.name"));
		System.out.println("os Version"+System.getProperty("Os.version"));
		System.out.println("java Version"+System.getProperty("Java.Version"));
		}
}
