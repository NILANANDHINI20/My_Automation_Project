package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AS05_LocatorByCss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		;
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		Thread.sleep(5000);
		WebElement Username = driver.findElement(By.className("form-control"));
		Username.sendKeys("Nilanandhini");
		WebElement Pass = driver.findElement(By.id("txtPassword"));
		Pass.sendKeys("Nilanandhini123");
		Thread.sleep(5000);
		WebElement LgnBtn = driver.findElement(By.name("Butsub"));
		LgnBtn.click();
		Thread.sleep(5000);
		driver.close();
	}

}
