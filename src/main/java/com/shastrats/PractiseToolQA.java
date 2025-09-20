package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PractiseToolQA {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/date-picker");
		driver.manage().window().maximize();
		WebElement element=driver.findElement(By.xpath("//div[contains(text(),\"Elements\")]"));
		element.click();
		WebElement textbox=driver.findElement(By.xpath("//span[contains(text(),\"Text Box\")]"));
		textbox.click();
		Actions action=new Actions(driver);
		WebElement scrol=driver.findElement(By.id("currentAddress-label"));
		action.scrollToElement(scrol).perform();
		WebElement fullname=driver.findElement(By.xpath("//input[@placeholder=\"Full Name\"]"));
		fullname.sendKeys("Aboli Sarade");
		WebElement email=driver.findElement(By.id("userEmail"));
		email.sendKeys("abolisarade1234@gmail.com");
		WebElement currentaddress=driver.findElement(By.id("currentAddress"));
		currentaddress.sendKeys("Navi Mumbai");
		WebElement scrol1=driver.findElement(By.id("permanentAddress-label"));
		action.scrollToElement(scrol1).perform();
		WebElement permantadress=driver.findElement(By.id("permanentAddress"));
		permantadress.sendKeys("Pune");
		WebElement submit=driver.findElement(By.id("submit"));
		submit.click();
		WebElement checkbox=driver.findElement(By.xpath("//span[contains(text(),\"Check Box\")]"));
		checkbox.click();
		WebElement scrol3=driver.findElement(By.xpath("//span[contains(text(),\"Home\")]"));
		action.scrollToElement(scrol3).perform();
		WebElement box=driver.findElement(By.xpath("//span[@class=\"rct-checkbox\"]"));
		box.click();
		System.out.println(box.isSelected());
		
		
		
		
		
				
	}

}
