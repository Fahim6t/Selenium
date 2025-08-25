package org.learnse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class Task1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		wd.manage().window().maximize();
		String url = "https://mail.google.com/mail/u/0/#inbox";
		wd.get(url);
		wd.manage().window().minimize();
		String title = wd.getTitle();
		if(title.equals("Welcome")) {
			System.out.println("Pass");
		}else {
			System.out.println("Fail");
		}
		System.out.println(wd.getCurrentUrl());
		Thread.sleep(5000);
		wd.close();
		

	}

}
