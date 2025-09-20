package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Productdeatilpage {
	
	public static void main(String[] args) {
		
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("https://automationexercise.com/");
		 driver.manage().window().maximize();
		 WebElement productsbutton=driver.findElement(By.xpath("//a[@href=\"/products\"]"));
		 productsbutton.click();
		 WebElement allproductpage=driver.findElement(By.xpath("//h2[contains(text(),\"All Products\")]"));
        System.out.println( allproductpage.isDisplayed());
        WebElement allitems=driver.findElement(By.xpath("//div[@class=\"features_items\"]"));
        System.out.println(allitems.isDisplayed());
        WebElement firstproduct=driver.findElement(By.xpath("//a[@href=\"/product_details/1\"]"));
        firstproduct.click();
        WebElement productdeatails=driver.findElement(By.xpath("//div[@class=\"product-information\"]"));
       System.out.println( productdeatails.isDisplayed());
       
       WebElement productname=driver.findElement(By.xpath("//h2[contains(text(),\"Blue Top\")]"));
       System.out.println(productname.isDisplayed());
       productname.getText();
       
       WebElement category=driver.findElement(By.xpath("//p[contains(text(),\"Category: Women > Tops\")]"));
       System.out.println( category.isDisplayed());
       category.getText();
       
       WebElement price=driver.findElement(By.xpath("//span[contains(text(),\"Rs. 500\")]"));
       System.out.println( price.isDisplayed());
       price.getText();
       
       WebElement Avalibility=driver.findElement(By.xpath("//b[contains(text(),\"Availability:\")]"));
       System.out.println( Avalibility.isDisplayed());
       Avalibility.getText();
       
       WebElement Condition=driver.findElement(By.xpath("//b[contains(text(),\"Condition:\")]"));
       System.out.println( Condition.isDisplayed());
       Condition.getText();

       
       WebElement Brand=driver.findElement(By.xpath("//p[contains(text(),\" Polo\")]"));
       System.out.println( Brand.isDisplayed());
       Brand.getText();
       
       
       
       

	}

	
	
	
}
