package com.test.homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.pages. Subscriptioncartpage ;

public class Subscriptionpagetest {
	
	public static void main(String[] args) {
		
	     ChromeDriver driver=new ChromeDriver();
         driver.get(Subscriptioncartpage.homepageURL);
         driver.findElement(By.xpath(Subscriptioncartpage.cartbuttonURL)).click();
         Actions action=new Actions(driver);
         //driver.findElement(By.xpath(Subscriptioncartpage.footerURL)).action.scrollToElement(findElement(By.xpath(Subscriptioncartpage.footerURL)).perform();
		 action.scrollToElement(driver.findElement(By.xpath(Subscriptioncartpage.footerURL))).perform();
		 driver.findElement(By.xpath(Subscriptioncartpage.emailURL)).sendKeys("abolisarade1234@gmail.com");
         driver.findElement(By.xpath(Subscriptioncartpage.submitbuttonURL)).click();	
	}
	
    
     
		

}
