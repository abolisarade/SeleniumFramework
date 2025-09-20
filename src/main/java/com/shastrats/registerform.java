package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class registerform {
	
	public static void main(String[] args) {
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://vinothqaacademy.com/demo-site/");
		
		WebElement r1=driver.findElement(By.xpath("//label[contains(text(),\"First Name \")]//parent::li//input"));
		r1.click();
		r1.sendKeys("Aboli");
		WebElement r2=driver.findElement(By.xpath("//label[contains(text(),\"Last Name  \")]//parent::li//input"));
		r2.click();
		r2.sendKeys("Sarade");
		WebElement r3=driver.findElement(By.xpath("//input[@value=\"Female\"]"));
         r3.click();
         WebElement r4=driver.findElement(By.xpath("//input[@value=\"Selenium WebDriver\"]"));
         r4.click();
         WebElement r5=driver.findElement(By.xpath("//input[@id=\"vfb-13-address\"]"));
         r5.click();
         r5.sendKeys("Hinjewadi Phase 1");
         WebElement r6=driver.findElement(By.xpath("//input[@id=\"vfb-13-address-2\"]"));
         r6.click();
         r6.sendKeys("Hinjewadi");
       //input[@id="vfb-13-city"]
         WebElement r7=driver.findElement(By.id("vfb-13-city\""));
         r7.click();
         r7.sendKeys("Minakshi Building");
         
         
         
         
         
         
         
         
         
         
         
         
        
		
		
		
	}
}
