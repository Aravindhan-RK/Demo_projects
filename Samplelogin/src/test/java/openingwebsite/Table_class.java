package openingwebsite;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table_class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver chrome = new ChromeDriver();
		chrome.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		WebElement table = chrome.findElement(By.tagName("table"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		for(WebElement row:rows) {
		List<WebElement> cells = table.findElements(By.tagName("td"));	
		for(WebElement cell:cells) {
			System.out.println(cell.getText()+"\t");
		}
		System.out.println();
		}
	}

}
