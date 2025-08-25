package org.learnse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingElements {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		wd.get("https://www.saucedemo.com/");
		wd.findElement(By.id("user-name")).sendKeys("standard_user");
		wd.findElement(By.id("password")).sendKeys("secret_sauce");
		wd.findElement(By.id("login-button")).click();
		//wd.findElement(By.className("submit-button btn_action")).click();
		Thread.sleep(3000);
		
		//wd.findElement(By.linkText("I forget "))
		wd.manage().window().maximize();
		

	}

}
