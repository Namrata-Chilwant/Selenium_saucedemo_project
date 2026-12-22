
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {
	@Test
	public static void main(String[] args) {

		// Step 1: Initialize Chrome WebDriver
		WebDriver driver = new ChromeDriver();

		// Step 2: Maximize browser
		driver.manage().window().maximize();

		// Step 3: Open website
		driver.get("https://www.google.com");

		// Step 4: Get page title
		String title = driver.getTitle();

		System.out.println("Page Title: " + title);

		// Step 5: Close browser
		driver.quit();
	}
}
