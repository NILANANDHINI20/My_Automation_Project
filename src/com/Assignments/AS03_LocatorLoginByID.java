package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AS03_LocatorLoginByID {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		driver.manage().window().maximize();
		driver.findElement(By.id("txtCustomerID")).sendKeys("Nilanandhini");
		driver.findElement(By.id("txtPassword")).sendKeys("Nilanandhini123");
		Thread.sleep(5000);
		driver.findElement(By.id("Butsub")).click();
		Thread.sleep(5000);
		driver.close();

	}

}
