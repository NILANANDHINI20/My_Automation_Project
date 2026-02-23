package com.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AS08_ReddifFormbyCss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[placeholder=\"Enter your full name\"]")).sendKeys("Nilanandhini");
		driver.findElement(By.cssSelector("input[placeholder=\"Enter Rediffmail ID\"]")).sendKeys("Nilanandhinikr");
		driver.findElement(By.cssSelector("input[placeholder=\"Enter password\"]")).sendKeys("Nila123");
		driver.findElement(By.cssSelector("input[placeholder=\"Retype password\"]")).sendKeys("Nila123");
		driver.findElement(By.cssSelector("select[onchange=\"fieldTrack(this);\"]")).sendKeys("20");
		driver.findElement(By.cssSelector("select[class=\"middle month\"]")).sendKeys("MAR");
		driver.findElement(By.cssSelector("select[class=\"year\"]")).sendKeys("1993");
		driver.findElement(By.cssSelector("input[value=\"f\"]")).click();
		driver.findElement(By.cssSelector("select[onchange=\"showothcity();fieldTrack(this);\"]")).sendKeys("Salem");
		driver.findElement(By.cssSelector("input[placeholder=\"Enter recovery email\"]")).sendKeys("testmail@gmail.com");
		driver.findElement(By.cssSelector("input[onkeyup=\"allowOnlyNumber(this)\"]")).sendKeys("9874561230");
		Thread.sleep(5000);
		// driver.findElement(By.cssSelector("input[value=\"Login\"]")).click();
		// Thread.sleep(5000);
		driver.close();
	}

}
