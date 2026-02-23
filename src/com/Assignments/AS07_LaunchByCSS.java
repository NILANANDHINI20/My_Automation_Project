package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AS07_LaunchByCSS {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
       
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[placeholder=\"Username\"]")).sendKeys("Nilanandhini");
		driver.findElement(By.cssSelector("input[placeholder=\"Password\"]")).sendKeys("Nilanandhini123");
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("input[value=\"Login\"]")).click();
		Thread.sleep(5000);
		driver.close();
	}

}
