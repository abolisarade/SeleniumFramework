package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.shastrats.AEhome1;

public class AEproduct2 {
	
	
	@Test
	public void D() {
		
		WebElement product=AEhome1.driver.findElement(By.xpath("//a[@href=\"/products\"]"));
		product.click();
		WebElement brand=AEhome1.driver.findElement(By.xpath("//div[@class=\"brands-name\"]"));
		Boolean visiblee=(brand.isDisplayed());
		Assert.assertEquals(visiblee, true);
		WebElement POLO=AEhome1.driver.findElement(By.xpath("//a[@href=\"/brand_products/Polo\"]"));
		System.out.println(POLO.getText());
		WebElement poloquantity=AEhome1.driver.findElement(By.xpath("//span[@class=\"pull-right\" and contains(text(),\"(6)\")]"));
		System.out.println("Quantity of POLO is" + poloquantity.getText());
		WebElement HM=AEhome1.driver.findElement(By.xpath("//a[@href=\"/brand_products/H&M\"]"));
	    System.out.println(HM.getText());
	    WebElement HMquantity=AEhome1.driver.findElement(By.xpath("//a[@href=\"/brand_products/H&M\"]//child::span"));
	    System.out.println("Quantity of H&M is" + HMquantity.getText());
	    WebElement madame=AEhome1.driver.findElement(By.xpath("//a[@href=\"/brand_products/Madame\"]"));
	    System.out.println(madame.getText());
	    WebElement madamequantity=AEhome1.driver.findElement(By.xpath("//a[@href=\"/brand_products/Madame\"]//child::span"));
	    System.out.println("Quantity of MADAME is" + madamequantity.getText());
	    
	
	}
	

}
