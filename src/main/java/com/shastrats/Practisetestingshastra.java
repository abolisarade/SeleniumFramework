package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Practisetestingshastra {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.testingshastra.com/#");
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement popup=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@aria-label=\"Close\"]")));
		popup.click();
		//WebElement logo=driver.findElement(By.xpath("//a[@href=\"https://testingshastra.com/\"]"));
		//Boolean tslogo=logo.isDisplayed();
		//Assert.assertEquals(true, tslogo);
		WebElement hire=driver.findElement(By.xpath("//a[contains(text(),\"Hire From Us\")]"));
		hire.click();
		Actions action=new Actions(driver);
		WebElement enquire=driver.findElement(By.xpath("//button[contains(text(),\"Request A Call Back\")]"));
		action.scrollToElement(enquire).perform();
		WebElement name=driver.findElement(By.xpath("//input[@id=\"wpforms-11307-field_0\"]"));
		name.sendKeys("Aboli");
		WebElement mobile=driver.findElement(By.xpath("//input[@id=\"wpforms-11307-field_13\"]"));
	    mobile.sendKeys("9960949632");
	    WebElement email=driver.findElement(By.xpath("//input[@id=\"wpforms-11307-field_1\"]"));
	    email.sendKeys("abolisarade1234@gmail.com");
	    WebElement lookingfor=driver.findElement(By.xpath("//select[@id=\"wpforms-11307-field_6\"]"));
	    lookingfor.click();
	    Select select=new Select(lookingfor);
	    select.selectByIndex(2);
	    WebElement branch=driver.findElement(By.xpath("//select[@id=\"wpforms-11307-field_8\"]"));
	    Select select1=new Select(branch);
        branch.click();
	    select1.selectByIndex(1);
	    WebElement refrence=driver.findElement(By.xpath("//select[@id=\"wpforms-11307-field_16\"]"));
	    refrence.click();
	    Select select2=new Select(refrence);
	    select2.selectByIndex(2);
	    WebDriverWait wait2=new WebDriverWait(driver,Duration.ofSeconds(05));
	    WebElement request=wait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type=\"submit\"]")));
	    request.click();
	   //WebElement thankyou=driver.findElement(By.xpath("//h2[contains(text(),\"Thank You\")][1]"));
	    //Boolean message=thankyou.isDisplayed();
	    //Assert.assertEquals(true, message);
	    driver.quit();
	    		
	    		
	    		
	    		
	    		
	    		
	    		
	    		
	    		
	    		
	    		
		
		
		
		
	}
	
	
	
	
	
	
	
	

}
