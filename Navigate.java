package org.learnse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd1 = new ChromeDriver();
		wd1.get("https://leetcode.com/");
		Thread.sleep(3000);
		wd1.get("https://www.geeksforgeeks.org/");
		Thread.sleep(3000);
		wd1.navigate().back();
		Thread.sleep(3000);
		wd1.navigate().forward();
		wd1.navigate().refresh();
		
		System.out.println(wd1.manage().window().getSize());

	}

}
