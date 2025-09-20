package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class seleniumdemo {
	
	public static void main(String[] args) throws InterruptedException {
		//int x;
		//int y;
		
		ChromeDriver driver=new ChromeDriver();
		//EdgeDriver driver1=new EdgeDriver();
		driver.get("https://ibgvusverification.neeyamo.com/LoginForgotPassword.aspx");
		//Thread.sleep(5000);
		//driver.get("https://www.linkedin.com/in/aboli-sarade-4985a520b/");
		String s=driver.getTitle();
		System.out.println(s);
		//driver.getCurrentUrl();
		//System.out.println(driver.getCurrentUrl());
		//driver.getPageSource();
		//System.out.println(driver.getPageSource());
		//driver.close();
		//driver1.quit();
		//driver.getWindowHandle();
		//System.out.println(driver.getWindowHandle());
		//driver.getWindowHandles();
		//System.out.println(driver.getWindowHandles());
		//driver.manage().window().minimize();
		//driver.manage().window().maximize();
		//driver.manage().window().fullscreen();
		//driver.manage().window().getSize();
		//System.out.println(driver.manage().window().getSize());
		//driver.manage().window().getPosition();
		//System.out.println(driver.manage().window().getPosition());
		
		//driver.manage().window().setSize(new Dimension(100, 11));
		//driver.manage().window().setPosition(new Point(50, 10));	

		
//manage with window,cookies,Timwout.
		//driver.navigate().to("https://www.linkedin.com/in/aboli-sarade-4985a520b/");
		//driver.navigate().back();
		//driver.navigate().forward();
		//driver.navigate().refresh();
		//System.out.println(driver.manage().window().minimize());
		//driver.get("https://www.orangecrm.com/");
		WebElement e= driver.findElement(By.xpath("//input[@name=\"LoginNameTextBox\"]"));
		e.click();
		e.sendKeys("107315");
		WebElement e1= driver.findElement(By.xpath("//input[@type=\"submit\"]"));
		e1.click();
		

		
		
		
		
		
		
	    	}

}
