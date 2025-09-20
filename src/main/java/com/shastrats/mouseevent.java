package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class mouseevent {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		Actions action=new Actions(driver);
		//WebElement me=driver.findElement(By.xpath("//div[contains(text(),\"Drag Me\")]"));
		//me.click();
		///WebElement m1=driver.findElement(By.xpath("//a[contains(text(),\"Demo Sites\")]"));
		//action.moveToElement(m1).perform();
		//WebElement button=driver.findElement(By.id("dblclick"));
		//action.doubleClick(button).perform();
		//WebElement button1=driver.findElement(By.id("rightclick"));
		//action.contextClick(button1).perform();
		//WebElement tb=driver.findElement(By.xpath("//input[@title=\"Enter First Name\"]"));
	    //action.moveToElement(tb).perform();
		//tb.click();
		WebElement dg=driver.findElement(By.xpath("//div[contains(text(),\"Drag Me\")]"));
		//action.clickAndHold().moveToElement(dg,500,700).build().perform();
	    //action.clickAndHold(dg).perform();
		WebElement drdp=driver.findElement(By.xpath("//div[contains(text(),\"Drop Here\")]"));
		//action.clickAndHold(dg).moveToElement(drdp).build().perform();

		
		
		

		
		

		
		
	}

}
