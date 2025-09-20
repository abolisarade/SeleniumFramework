package com.test.homepage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.pages.Addproductincart;

public class Addproductincarttest {
	
	public static void main(String[] args) {
		
		 ChromeDriver driver=new ChromeDriver();
		 
		 driver.get(Addproductincart.hompageURL);
		 WebElement homepage=driver.findElement(By.xpath("//a[@href=\"/\"and@style=\"color: orange;\"]"));
		 Boolean b=homepage.isDisplayed();
		 Assert.assertEquals(b, true);
		 driver.findElement(By.xpath(Addproductincart.productbutton)).click();
		 Actions action=new Actions(driver);
         action.moveToElement(driver.findElement(By.xpath(Addproductincart.firstproduct)));
         driver.findElement(By.xpath(Addproductincart.addcart)).click();
         driver.findElement(By.xpath(Addproductincart.continueshopping)).click();
         action.moveToElement(driver.findElement(By.xpath(Addproductincart.secondproduct)));
         driver.findElement(By.xpath(Addproductincart.addcart2)).click();
         driver.findElement(By.xpath(Addproductincart.viewcart)).click();
         WebElement viewcartiteam=driver.findElement(By.xpath(Addproductincart.cartiteam));
         Boolean b1=viewcartiteam.isDisplayed();
         Assert.assertEquals(b1, true);
         
//         WebElement price=driver.findElement(By.xpath(Addproductincart.cartiteam));
//         Boolean b2=viewcartiteam.isDisplayed();
//         Assert.assertEquals(b2, true);
//         WebElement quantity=driver.findElement(By.xpath(Addproductincart.cartiteam));
//         Boolean b3=viewcartiteam.isDisplayed();
//         Assert.assertEquals(b3, true);
//         WebElement totalprice=driver.findElement(By.xpath(Addproductincart.cartiteam));
//         Boolean b4=viewcartiteam.isDisplayed();
//         Assert.assertEquals(b4, true);
		 
	}

}
