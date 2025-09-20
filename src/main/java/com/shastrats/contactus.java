package com.shastrats;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class contactus {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		WebElement contactbutton=driver.findElement(By.xpath("//a[@href=\"/contact_us\"]"));
		contactbutton.click();
		WebElement getintouch=driver.findElement(By.xpath("//h2[contains(text(),\"Get In Touch\")]"));
	    System.out.println(getintouch.isDisplayed());
		WebElement name=driver.findElement(By.name("name"));
		name.click();
		name.sendKeys("Aboli");
		WebElement email=driver.findElement(By.name("email"));
		email.click();
		email.sendKeys("abolisarade1234@gmail.com");
		WebElement subject=driver.findElement(By.name("subject"));
		subject.click();
		subject.sendKeys("Inquiry");
		WebElement message=driver.findElement(By.id("message"));
		message.click();
		message.sendKeys("Is selenium is great ?");
	    WebElement s=driver.findElement(By.xpath("//h2[contains(text(),\"Subscription\")]"));
	    Actions action=new Actions(driver);
		action.scrollToElement(s).perform();
        WebElement file=driver.findElement(By.name("upload_file"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		File f=new File("C:\\Users\\kk\\eclipse-workspace\\Practice\\Files\\AboliSaradeResume (1).pdf");
		file.sendKeys(f.getAbsolutePath());
		WebElement submitbutton=driver.findElement(By.name("submit"));
		submitbutton.click();
		driver.switchTo().alert().accept();
		WebElement Message=driver.findElement(By.xpath("//div[contains(text(),\"Success! Your details have been submitted successfully.\")]"));
		System.out.println(Message.isDisplayed());
		System.out.println(Message.getText());

		
		
		
		
		
		
		
		
		
		
		
		
	}

}
