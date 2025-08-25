package org.learnse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoSelenium {

	public static void main(String[] args) throws InterruptedException {
		
		// To open chrome browser
		WebDriver wd = new ChromeDriver();
		
		// to open firefox browser
		//WebDriver fd = new FirefoxDriver();
		
		
		String url = "https://leetcode.com/"; 
		wd.get(url);
		//how to maximize and minimize website
		wd.manage().window().maximize();
		Thread.sleep(5000);
		wd.manage().window().minimize();
		System.out.println(wd.getTitle());
		System.out.println(wd.getCurrentUrl());
		wd.close();
		
		
		
		

	}

}
