package org.learnse;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetDimension {

	public static void main(String[] args) {
		WebDriver wd = new ChromeDriver();
		Dimension dimension = new Dimension(500, 600);
		wd.manage().window().setSize(dimension);
		wd.get("https://www.saucedemo.com/");
		

	}

}
