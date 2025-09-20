package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Searchproduct {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		WebElement home=driver.findElement(By.xpath("//a[@href=\"/\"and@style=\"color: orange;\"]"));
		System.out.println(home.isDisplayed());
		WebElement product=driver.findElement(By.xpath("//a[@href=\"/products\"]"));
		product.click();
		WebElement searchproduct=driver.findElement(By.id("search_product"));
		searchproduct.click();
		searchproduct.sendKeys("TOPS");
		WebElement searchsubmit=driver.findElement(By.id("submit_search"));
		searchsubmit.click();
		WebElement searchedproduct=driver.findElement(By.xpath("//h2[@class=\"title text-center\"]"));
		System.out.println(searchedproduct.isDisplayed());
		WebElement iteams=driver.findElement(By.xpath("//div[@class=\"features_items\"]\r\n"+ ""));
		System.out.println(iteams.isDisplayed());

		
		
		
		
		
		
		
		
	}

	
	
	
	
}
