package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotationswithattribute1 {
	
	static ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
		
	}
	
	@BeforeClass
	public void B() {
		
		driver.manage().window().maximize();
		
	}
	
	
	@Test(description="Alert exersices")
	public void C() {
		
		WebElement title=driver.findElement(By.xpath("//h1[contains(text(),\"Pop up boxes in HTML\")]"));
		Boolean pagecentre=title.isDisplayed();
		Assert.assertEquals(true, pagecentre);
	}
	
	

}
