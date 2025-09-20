package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Subscription {
	
	public static void main(String[] args) {
		  
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		WebElement home=driver.findElement(By.xpath("//a[@href=\"/\"and@style=\"color: orange;\"]"));
		System.out.println(home.isDisplayed());
		Actions action=new Actions(driver);
		WebElement footer=driver.findElement(By.xpath("//p[@class=\"pull-left\"]"));
		action.moveToElement(footer).perform();
		WebElement subscription=driver.findElement(By.xpath("//h2[contains(text()\"Subscription\")]\r\n"+ ""));
		System.out.println(subscription.isDisplayed());
		WebElement email=driver.findElement(By.id("susbscribe_email"));
		email.click();
		email.sendKeys("abolisarade1234@gmail.com");
	    WebElement sbutton=driver.findElement(By.id("subscribe"));
	    sbutton.click();
	    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
	    WebElement message=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),\"You have been successfully subscribed!\")]")));
	    driver.close();
	}

}
