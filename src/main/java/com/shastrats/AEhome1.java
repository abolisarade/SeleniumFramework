package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AEhome1 {
	
	static ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://automationexercise.com/");
		
		
	}
	@BeforeTest
	public void B() {
		
		driver.manage().window().maximize();
	}
	
	@Test
	public void C() {
		
		
		WebElement leftarrow=driver.findElement(By.xpath("//a[@class=\"left control-carousel hidden-xs\"]"));
		Boolean Larrowvisible=leftarrow.isDisplayed();
		Assert.assertEquals(true, Larrowvisible);
		WebElement Rightarrow=driver.findElement(By.xpath("//a[@class=\"right control-carousel hidden-xs\"]"));
	    Boolean Rarrowvisible=Rightarrow.isDisplayed();
	    Assert.assertEquals(true, Rarrowvisible);
	
	}

}
