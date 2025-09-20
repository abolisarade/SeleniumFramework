package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdriverlocators{
	
	public static void main(String[] args) {
		
		
		ChromeDriver driver=new ChromeDriver();
		//driver.get("https://ibgvinternational.neeyamo.com/");
		//WebElement w=driver.findElement(By.id("LoginButton"));
		//w.click();
		//WebElement w1=driver.findElement(By.name("LoginNameText"));
		//w1.click();
	    //WebElement w2=driver.findElement(By.className("btn"));
	    //w2.click();
		//WebElement w3=driver.findElement(By.tagName("a"));
		//w3.click();
		//WebElement w4=driver.findElement(By.linkText("Login Name"));
        //System.out.println(w4.getTagName());	
		//WebElement w5=driver.findElement(By.partialLinkText("User"));
		//w5.click();
		driver.get("https://www.orangecrm.com/");
		driver.manage().window().maximize();
		WebElement a1=driver.findElement(By.xpath("//a[@href=\"/modules.php\"]"));
		a1.click();
		driver.get("https://ibgvinternational.neeyamo.com/");
		WebElement a2=driver.findElement(By.id("LoginButton"));
		a2.click();
		WebElement a3=driver.findElement(By.name("LoginButton"));
		a3.click();
		WebElement a4=driver.findElement(By.className("link"));
		a4.click();
        WebElement a5= driver.findElement(By.tagName("img"));
        a5.click();
        WebElement a6=driver.findElement(By.linkText(""));
        a6.click();
        //WebElement a7=driver.findElement(by.pa)

		
		
		
		
		

	
		
		
	}

}
