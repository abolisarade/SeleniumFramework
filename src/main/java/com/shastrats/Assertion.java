package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Assertion {
	public static void main(String[] args) {
		
		//Hardassert(Testingsharsthra)
		ChromeDriver driver=new ChromeDriver();
		//driver.get("https://www.testingshastra.com/#");
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebElement callogo=driver.findElement(By.xpath("//a[@class=\"buttonizer-closed-0-0-25 buttonizer-button buttonizer-button-0-0-20\"]"));
		//Boolean callicon=callogo.isDisplayed();
		//Assert.assertEquals(callicon, true);
		//driver.quit();
		
		//driver.get("https://www.testingshastra.com/#");
		//driver.manage().window().maximize();
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebElement loginpopup=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),\" Registration Form\")]")));
		//Boolean registrationtitle=loginpopup.isDisplayed();
		//Assert.assertEquals(registrationtitle, true);
		//driver.quit();
		
		driver.get("https://www.testingshastra.com/#");		
		driver.manage().window().maximize();
		SoftAssert SA=new SoftAssert();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement callnow=driver.findElement(By.xpath("//div[contains(text(),\"Call Now\")]"));
		Boolean callnowlogo=callnow.isDisplayed();
		Assert.assertEquals(true, callnowlogo);
		WebElement connect=driver.findElement(By.xpath("//div[contains(text(),\"Connect With Us\")]"));
		Boolean connectlogo=connect.isDisplayed();
		Assert.assertNotNull(connectlogo);
		WebElement chatwithus=driver.findElement(By.xpath("//button[@class=\"widgetLabel tidio-p32l1d moveFromRightLabel-enter-done\"]"));
	    Boolean chatwithlogo=chatwithus.isEnabled();
	    Assert.assertEquals(true, chatwithlogo);
	    SA.assertAll();
	    driver.quit();
	
	
	}
	


}
