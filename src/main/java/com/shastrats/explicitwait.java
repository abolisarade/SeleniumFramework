package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class explicitwait {
	
	public static void main(String[] args) {
		
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("https://www.hyrtutorials.com/p/waits-demo.html?m=1");
		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		 driver.manage().window().maximize();
		 WebElement addtextbox1=driver.findElement(By.id("btn1"));
		 addtextbox1.click();
		 WebElement textbox1=wait.until(ExpectedConditions.elementToBeClickable(By.id("txt1")));
		 textbox1.click();
		 textbox1.sendKeys("Hie");
		 WebElement addtextbox2=driver.findElement(By.id("btn2"));
		 addtextbox2.click();
		 WebElement textbox2=wait.until(ExpectedConditions.elementToBeClickable(By.id("txt2")));
		 textbox2.click();
		 textbox2.sendKeys("Hello");
		
		
		
		//ChromeDriver driver=new ChromeDriver();
		//driver.get("https://cosmocode.io/automation-practice-handling-waits/?noamp=mobile");
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		//driver.manage().window().maximize();
		//WebElement checkbox=driver.findElement(By.xpath("//input[@name=\"displayInput\"]"));
		//checkbox.click();
		//Actions action=new Actions(driver);
		//action.scrollToElement(checkbox).perform();
        //WebElement firstname=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
		//firstname.click();
		//firstname.sendKeys("Jolle");
		//driver.close();		
		 
	}

}
