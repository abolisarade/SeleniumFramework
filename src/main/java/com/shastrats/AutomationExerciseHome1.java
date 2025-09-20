package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutomationExerciseHome1 {
	
	
	static ChromeDriver driver=new ChromeDriver();
	
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://automationexercise.com/");
	}
	
	@BeforeTest
	public void B() {
		
		driver.manage().window().maximize();
		
		
	}
	
	@Test(enabled=false)//milisecond 
	public void C()
	{		
	    WebElement homepagename=driver.findElement(By.xpath("//img[@alt=\"Website for automation practice\"]"));
	    homepagename.isDisplayed();
	   System.out.println( homepagename.getText());
	    WebElement Home=driver.findElement(By.xpath("//a[@href=\"/\" and @style=\"color: orange;\"]"));
		Home.click();
	
		
	}
	
	//Attributes
	//1.priority
	//2.description
	//3.timeOut
	//4.dependsonmethods
	//5.Enabled
	
	
	
	
	
	
	
	}
	
	
	
	


