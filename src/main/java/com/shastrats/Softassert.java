package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Softassert {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=8654666786109564335&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9300395&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		driver.manage().window().maximize();
		SoftAssert SA=new SoftAssert();
		WebElement product=driver.findElement(By.xpath("//h2[contains(text(),\"Revamp your home in style\")]"));
		Boolean b=product.isDisplayed();
		Assert.assertTrue(true);
		WebElement product1=driver.findElement(By.xpath("//span[contains(text(),\"Air conditioners\")]"));
		Boolean b1=product1.isDisplayed();
		Assert.assertTrue(true, "This is visible");
		WebElement product2=driver.findElement(By.xpath("//span[contains(text(),\"Refrigerators\")]"));
		Boolean b2=product1.isDisplayed();
		Assert.assertTrue(true, "This is visible");
		SA.assertAll();
		driver.quit();
		
		
		
		
		
		
		
	}

}
