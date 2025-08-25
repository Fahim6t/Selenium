package org.learnse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabHandlingDemo {

	public static void main(String[] args) {
		WebDriver wb = new ChromeDriver();
		wb.get("https://www.geeksforgeeks.org/");
		wb.switchTo().newWindow(WindowType.TAB);
		wb.get("https://leetcode.com/");
		

	}

}
//WebDriver driver=new ChromeDriver();
//WebDriver driver=new ChromeDriver();
//String pw=driver.getWindowHandle();
//driver.get("https://www.changepond.com/");
//driver.switchTo().newWindow(WindowType.TAB);
//String sw=driver.getWindowHandle();
//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//driver.manage().window().maximize();
//Thread.sleep(3000);
//driver.switchTo().window(pw);
////driver.navigate().back(); driver=new ChromeDriver();
//String pw=driver.getWindowHandle();
//driver.get("https://www.changepond.com/");
//driver.switchTo().newWindow(WindowType.TAB);
//String sw=driver.getWindowHandle();
//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//driver.manage().window().maximize();
//Thread.sleep(3000);
//driver.switchTo().window(pw);
////driver.navigate().back();pw=driver.getWindowHandle();
//driver.get("https://www.changepond.com/");
//driver.switchTo().newWindow(WindowType.TAB);
//String sw=driver.getWindowHandle();
//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//driver.manage().window().maximize();
//Thread.sleep(3000);
//driver.switchTo().window(pw);
////driver.navigate().back();

