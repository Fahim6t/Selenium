package org.learnse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) {
		WebDriver wb = new ChromeDriver();
		wb.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//p[text()='Invalid credentials']
		wb.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("fahim");
		wb.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("1234");
		WebElement check  = wb.findElement(By.xpath("//button[@type=\"submit\"]"));
		check.click();
	    WebElement error = wb.findElement(By.xpath("//p[text()='Invalid credentials']"));
		System.out.println(error.getText());

	}

}
