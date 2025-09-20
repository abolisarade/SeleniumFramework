package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class AnnotationsPratics2 {
	
	ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void A() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://helloskillio.com/");
		driver.manage().window().maximize();
		}
	
//	@BeforeClass
//	public void B() {
//		
//		WebElement popup=driver.findElement(By.xpath("//a[@aria-label=\"Close\"]"));
//	    popup.click();
//	    
//	}
	
	@BeforeMethod
	public void C() {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement chatbutton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-body\"")));
	    chatbutton.click();
	}
	
	@Test
	public void D() {
		
		WebElement chat=driver.findElement(By.xpath("//button[@class=\"tidio-10eo34u\"]"));
		chat.click();
		WebElement textbox=driver.findElement(By.id("id=\"new-message-textarea\""));
		textbox.sendKeys("Can you please confirm  automation testing course fees");
	    WebElement email=driver.findElement(By.xpath("//input[@placeholder=\"Enter your email...\"]"));
	    email.sendKeys("Abolisarade123@gmail.com");
	    WebElement send=driver.findElement(By.xpath("//button[@type=\"submit\"]"));
	    send.click();
	    WebElement minimize=driver.findElement(By.xpath("//button[@aria-label=\"Minimize\"]"));
	    minimize.click();
	   
	}   
	
	@Test
	public void E() {
		
		 WebElement enroll=driver.findElement(By.xpath("//span[contains(text(),\"Enroll Now\")]"));
		    enroll.click();
	}
	
	@AfterMethod
	public void F() {
		
		WebElement popup1=driver.findElement(By.xpath("//a[@aria-label=\"Close\"]"));
		popup1.click();
	}
	
	
	@AfterClass
	public void G() {
		WebElement phonenumber=driver.findElement(By.xpath("//span[contains(text(),\"+918484831616\")]"));
		System.out.println(phonenumber.getText());
	}
	
	@AfterSuite
	public void H() {
		driver.quit();
	}
	
	

}
