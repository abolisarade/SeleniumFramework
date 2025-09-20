package com.shastrats;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waits {
	
	public static void main(String[] args) {
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.testingshastra.com/");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().window().maximize();
		//WebElement w=driver.findElement(By.xpath("//a[@role=\"button\"and @href=\"#\"]"));
		WebElement sign=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@role=\"button\"and @href=\"#\"]")));
		sign.click();
        WebElement  w1=driver.findElement(By.xpath("//a[contains(text(),\"Student Zone\")]"));
        w1.click();
       WebElement w3=driver.findElement(By.xpath("//a[@href=\"https://www.testingshastra.com/assignment/\"]"));
        w3.click();
       
        WebElement w4=driver.findElement(By.xpath("//a[@href=\"https://helloskillio.com/implicit-wait-demo-assignment/\"]"));
        //w4.click();
        Actions action= new Actions(driver);
        action.moveToElement(w4).perform();
        action.scrollToElement(w4).perform();
        w4.click();
        WebElement w5=driver.findElement(By.id("name"));
        action.scrollToElement(w5).perform();
        w5.click();
        w5.sendKeys("Aboli");
        //WebElement button=driver.findElement(By.xpath("//button[contains(text(),\"Submit\")]"));
        //action.scrollToElement(button).perform();
        WebElement button= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),\"Submit\")]")));
        action.scrollToElement(button).perform();
        button.click();
        

	}

	
	
	
}
