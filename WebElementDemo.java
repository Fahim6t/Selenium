package org.learnse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementDemo {

	public static void main(String[] args) {
		WebDriver wd = new ChromeDriver();
		wd.get("https://demoqa.com/automation-practice-form");
		wd.manage().window().maximize();
		WebElement we = wd.findElement(By.id("firstName"));
		we.click();
		we.sendKeys("Fahim");
		//we.clear();
		System.out.println(we.isDisplayed());
		System.out.println(we.isEnabled());
		
		WebElement gender = wd.findElement(By.xpath("//input[@value=\"Male\"]"));
		System.out.println(gender.isEnabled());
		System.out.println(gender.isSelected());
		
		WebElement submit = wd.findElement(By.xpath("//button[@id=\"submit\"]"));
		System.out.println(submit.isEnabled());
		
		System.out.println(submit.getTagName());
		
		System.out.println(we.getSize());
		System.out.println(we.getLocation());
		
		System.out.println(we.getAttribute("value"));
		
		
		WebElement dropDown = wd.findElement(By.xpath("//div[@id=\"state\"]"));
		//System.out.println(dropDown.getAttribute());

	}

}
