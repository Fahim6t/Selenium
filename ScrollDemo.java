package org.learnse;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDemo {

	public static void main(String[] args) {
		WebDriver wb = new ChromeDriver();
		wb.get("");
		wb.manage().window().maximize();
		
		JavascriptExecutor je = (JavascriptExecutor) wb;
		//je.executeScript(null, args);
	}

}
