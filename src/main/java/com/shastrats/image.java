package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class image {
	
	
	
	public static void main(String[] args) {
		
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.orangecrm.com/");
	WebElement im=driver.findElement(By.xpath("//img[@src=\"img/orange-crm-customer-management-system.jpg\"]"));
	System.out.println(im.isDisplayed());
   System.out.println(im.getAttribute("src"));
   System.out.println(im.getSize());
   System.out.println(im.getLocation());
	System.out.println(im.getTagName());
	im.clear();
	
	}

}
