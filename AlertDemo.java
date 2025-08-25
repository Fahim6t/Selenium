package org.learnse;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wb = new ChromeDriver();
		wb.get("https://demo.automationtesting.in/Alerts.html");
		wb.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement button = wb.findElement(By.xpath("//button[@onclick=\'alertbox()\']"));
		button.click();
		
		Alert alert = wb.switchTo().alert();
		Thread.sleep(2000);
		System.out.println(alert.getText());
		alert.accept();
		
		WebElement sButton = wb.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']"));
		sButton.click();
		
		WebElement button2 = wb.findElement(By.xpath("//button[@onclick='confirmbox()']"));
		button2.click();
		
		Alert alert2 = wb.switchTo().alert();
		Thread.sleep(2000);
		System.out.println(alert2.getText());
		alert2.accept();

	}

}
