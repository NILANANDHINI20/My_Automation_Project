package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AS06_FacbookLaunch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement UName = driver.findElement(By.cssSelector("input[placeholder=\"Email address or phone number\"]"));
		UName.sendKeys("test@gmail.com");
		WebElement PWord = driver.findElement(By.id("pass"));
		PWord.sendKeys("test@123");
		WebElement LGbtn = driver.findElement(By.name("login"));
		LGbtn.click();
		Thread.sleep(6000);
		driver.close();

	}

}
