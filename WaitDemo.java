package org.learnse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitDemo {

	public static void main(String[] args) {
		WebDriver wb = new ChromeDriver();
		wb.get("https://www.tutorialspoint.com/selenium/practice/login.php");
		WebElement user = wb.findElement(By.id("email"));
		wb.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		user.sendKeys("fahim");

	}

}
