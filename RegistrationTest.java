package org.learnse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RegistrationTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver wd = new ChromeDriver();
		String url = "https://demo.automationtesting.in/Register.html";
		wd.get(url);
		wd.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("Fahim");
		wd.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys("Iqbal");
		
		wd.findElement(By.xpath("//textarea[@rows]")).sendKeys("no.18, abc, vandalor-48");
		
		wd.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("fahim@gmail.com");
		
		wd.findElement(By.xpath("//input[@type=\"tel\"]")).sendKeys("1234567890");
		
		wd.findElement(By.xpath("//input[@value=\"Male\"]")).click();
		
		wd.findElement(By.id("msdd")).click();
		Thread.sleep(2000);
		wd.findElement(By.xpath("//a[contains(text(),'Japanese')]")).click();

		
		Select select = new Select(wd.findElement(By.id("Skills")));
		select.selectByVisibleText("APIs");
		
		wd.findElement(By.id("countries")).click();
		
		Select s2 = new Select(wd.findElement(By.id("country")));
		s2.selectByValue("India");
		
		Select year = new Select(wd.findElement(By.id("yearbox")));
		year.selectByValue("2001");
		
		Select month = new Select(wd.findElement(By.xpath("//select[@placeholder=\"Month\"]")));
		month.selectByVisibleText("July");
		
		Select day = new Select(wd.findElement(By.xpath("//select[@placeholder=\"Day\"]")));
		day.selectByVisibleText("21");
		
		wd.findElement(By.id("firstpassword")).sendKeys("12345");
		wd.findElement(By.id("secondpassword")).sendKeys("12345");
		
		wd.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\fahim.i\\Downloads\\Idly.jpg");
		
//		driver.findElement(By.xpath("//span[@role='combobox']")).click();
//		driver.findElement(By.xpath("//li[contains(text(),'India')]")).click();

 
		
		
		wd.findElement(By.id("submitbtn")).click();
		
	}

}
