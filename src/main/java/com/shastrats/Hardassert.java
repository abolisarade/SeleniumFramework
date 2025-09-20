package com.shastrats;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Hardassert {
	
	public static void main(String[] args) {
		
		
		ChromeDriver driver=new ChromeDriver();
		//driver.get("https://www.selenium.dev/");
		//driver.manage().window().maximize();
		//WebElement A=driver.findElement(By.xpath("//a[@href=\"https://seleniumconf.com/submit-a-talk/\"]"));	
		//WebElement E=driver.findElement(By.xpath("//a[@href=\"https://seleniumconf.com/submit-a-talk/\"]"));
		//Boolean Actual=A.isDisplayed();
		//Boolean Expected=E.isDisplayed();
        //Assert.assertEquals(Actual,Expected);
        //System.out.println("Test case is run");
       // driver.quit();
		
        //driver.get("https://automationexercise.com/");
        //driver.manage().window().maximize();
        //WebElement img1=driver.findElement(By.xpath("//img[@src=\"/static/images/home/girl2.jpg\"]"));
        //Boolean Actualimg=img1.isDisplayed();
        //WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        //WebElement img2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@src=\"/static/images/home/girl1.jpg\"]")));
        //Boolean Expectedimg=img2.isDisplayed();
        //Assert.assertNotEquals(Actualimg, Expectedimg);
        //System.out.println("This is not Equal");
		 //driver.quit();
		
		//driver.get("https://www.selenium.dev/");
		//driver.manage().window().maximize();
		//WebElement text=driver.findElement(By.xpath("//p[contains(text(),\"What you do with that power is entirely up to you.\")]"));
        //Boolean Expectedtext=text.isEnabled();
        //Assert.assertTrue(true, "This is visible");
        //driver.quit();
        
        //driver.get("https://www.selenium.dev/");
		//driver.manage().window().maximize();
		//WebElement text=driver.findElement(By.xpath("//p[contains(text(),\"What you do with that power is entirely up to you.\")]"));
        //Boolean Expectedtext=text.isEnabled();
        //Assert.assertTrue(false, "This is visible");
        //driver.quit();
        
        driver.get("https://www.selenium.dev/");
        driver.manage().window().maximize();
        List<WebElement> allLinks = driver.findElements(By.tagName("g"));
       Assert.assertNull(allLinks);
       //Assert.assertNull(visible);
        //driver.quit();
        
		//driver.get("https://www.selenium.dev/");
		//driver.manage().window().maximize();
		//WebElement A=driver.findElement(By.xpath("//a[@href=\"https://seleniumconf.com/submit-a-talk/\"]"));	
		//WebElement E=driver.findElement(By.xpath("//a[@href=\"https://seleniumconf.com/submit-a-talk/\"]"));
		//Boolean Actual=A.isDisplayed();
		//Boolean Expected=E.isDisplayed();
        //Assert.assertSame(Actual, Expected);
        //System.out.println("Test case is run");
        //driver.quit();
        
        
        //driver.get("https://www.selenium.dev/");
		//driver.manage().window().maximize();
		//WebElement A=driver.findElement(By.xpath("//a[@href=\"https://seleniumconf.com/submit-a-talk/\"]"));	
		//WebElement E=driver.findElement(By.xpath("//a[@href=\"https://seleniumconf.com/submit-a-talk/\"]"));
		//Boolean Actual=A.isDisplayed();
		//Boolean Expected=E.isDisplayed();
        //Assert.assertNotSame(Actual, Expected, "Test case is not same");
        //driver.quit();
        
        
        

		

	}

}
