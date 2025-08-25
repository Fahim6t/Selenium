package org.learnse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task3 {

	public static void main(String[] args) {
		WebDriver wb = new ChromeDriver();
		wb.get("https://demo.guru99.com/test/drag_drop.html");
		wb.manage().window().maximize();
		
		Actions action = new Actions(wb);
		
		WebElement drag1 = wb.findElement(By.xpath("//a[text()=' BANK ']"));
		WebElement drop1 = wb.findElement(By.id("bank"));
		
		
		action.dragAndDrop(drag1, drop1).build().perform();

		WebElement drag2 = wb.findElement(By.xpath("//a[text()=' 5000']"));
		WebElement drop2 = wb.findElement(By.id("amt8"));
		
		
		action.dragAndDrop(drag2, drop2).build().perform();

		
		
	}

}
