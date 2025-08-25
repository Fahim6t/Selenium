package org.learnse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDropDemo {

	public static void main(String[] args) {
		WebDriver wb = new ChromeDriver();
		wb.get("https://demo.automationtesting.in/Static.html");
		wb.manage().window().maximize();
		
		Actions action = new Actions(wb);
		
		WebElement drag1 = wb.findElement(By.id("angular"));
		WebElement drop1 = wb.findElement(By.id("droparea"));
		
		action.dragAndDrop(drag1, drop1).build().perform();
		
		WebElement drag2 = wb.findElement(By.id(""));
		WebElement drop2 = wb.findElement(By.id(""));
		
		action.dragAndDrop(drag2, drop2).build().perform();
		
		
		//wb.close();
		

	}

}
