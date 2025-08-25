package org.learnse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd=new ChromeDriver();
		String firstTab=wd.getWindowHandle();
		wd.get("https://www.geeksforgeeks.org/");
		wd.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(1000);
		String secondTab=wd.getWindowHandle();
		wd.get("https://leetcode.com/");
		wd.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(1000);
		String thirdTab=wd.getWindowHandle();
		wd.get("https://ess.changepond.com/#/");
		Thread.sleep(1000);
		
		
		wd.switchTo().window(firstTab);
		Thread.sleep(1000);
		wd.switchTo().window(secondTab);
		Thread.sleep(1000);
		wd.switchTo().window(thirdTab);
		Thread.sleep(1000);
		wd.switchTo().window(secondTab);
		Thread.sleep(1000);
		wd.switchTo().window(firstTab);
		Thread.sleep(1000);
		wd.switchTo().window(thirdTab);
		
		Thread.sleep(1000);
		wd.switchTo().window(thirdTab).close();
		Thread.sleep(1000);
		
		wd.quit();
		

	}

}
