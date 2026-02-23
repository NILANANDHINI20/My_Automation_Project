package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AS04_LaunchingGoogleYatra {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		WebElement Enter = driver.findElement(By.className("gLFyf"));
		Thread.sleep(5000);
		Enter.sendKeys("Pattankodoli Yatra 2025");
		//WebElement Click = driver.findElement(By.name("btnK"));
		//Click.click();
		Enter.sendKeys(Keys.ENTER);
		Thread.sleep(10000);
		driver.close();

	}

}
