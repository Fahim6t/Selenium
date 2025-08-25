package org.learnse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick_DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wb = new ChromeDriver();
		wb.get("https://www.tutorialspoint.com/selenium/practice/login.php");
		WebElement user = wb.findElement(By.id("email"));
		Actions action = new Actions(wb);
		action.moveToElement(user).click().build().perform();
		Thread.sleep(2000);
		action.contextClick(user).build().perform();
		Thread.sleep(2000);
		user.sendKeys("fahim");
		Thread.sleep(2000);
		action.doubleClick(user).build().perform();
		Thread.sleep(2000);
		

	}     

}
