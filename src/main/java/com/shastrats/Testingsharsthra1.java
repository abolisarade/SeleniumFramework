package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Testingsharsthra1 {
	
	static ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void A() {
		driver.get("https://helloskillio.com/");
		
		}
	
	@BeforeClass
	public void B() {
		
		driver.manage().window().maximize();
	}
	
	@Test(description="Welcome to TestingShasthra")
	public void c() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement popup=driver.findElement(By.xpath("//a[@aria-label=\"Close\"]"));
		popup.click();
		
	}

}
