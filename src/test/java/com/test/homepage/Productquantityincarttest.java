package com.test.homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.pages.Productquantityincart;

public class Productquantityincarttest {
	
	public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get( Productquantityincart.homepage);
	WebElement homepage=driver.findElement(By.xpath(Productquantityincart.homepage));
	Boolean b=homepage.isDisplayed();
	Assert.assertEquals(true, b);
	driver.findElement(By.xpath(Productquantityincart.viewproduct)).click();
	WebElement viewdeatils=driver.findElement(By.xpath(Productquantityincart.homepage));
	Boolean b1=viewdeatils.isDisplayed();
	Assert.assertEquals(true, b1);
	driver.findElement(By.xpath(Productquantityincart.quantity)).click();
	
}

}
