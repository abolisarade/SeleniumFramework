package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class Test1 {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://candymapper.com/");
		driver.manage().window().fullscreen();
		WebElement popup=driver.findElement(By.id("popup-widget307423-close-icon"));
		popup.click();
		WebElement EN=driver.findElement(By.xpath("//p[contains(text(),\"EN\")][1]"));
		System.out.println(EN.getText());
		String vissiblity=EN.getText();
		Assert.assertEquals("EN",vissiblity);
		WebElement MORE=driver.findElement(By.xpath("//a[@data-aid=\"NAV_MORE\"]"));
		MORE.click();
		Actions action=new Actions(driver);
		WebElement scrol=driver.findElement(By.xpath("//ul[@id=\"more-307306\"]//child::li[@data-ux=\"ListItem\"][14]"));
		action.scrollToElement(scrol).perform();
		WebElement lastelement=driver.findElement(By.xpath("//ul[@id=\"more-307306\"]//child::li[@data-ux=\"ListItem\"][14]"));
		System.out.println(lastelement.isDisplayed());
		System.out.println(lastelement.getText());
		driver.quit();
		
		
		
		
	}

	
	
	
}
