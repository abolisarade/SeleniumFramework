package com.test.homepage;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.filesystem.model.File;
import org.openqa.selenium.interactions.Actions;

import com.pages.Orangecrm;

public class Orangecrmtest {
	
	public static void main(String[] args) {
		
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(Orangecrm.homepage);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement username1=driver.findElement(By.xpath(Orangecrm.username));
		username1.click();
		username1.sendKeys("Admin");
		WebElement pass1=driver.findElement(By.xpath(Orangecrm.pass));
		pass1.click();
		pass1.sendKeys("admin123");
		driver.findElement(By.xpath(Orangecrm.login)).click();
		driver.findElement(By.xpath(Orangecrm.PIM)).click();
		driver.findElement(By.xpath(Orangecrm.Addemploye)).click();
		WebElement name=driver.findElement(By.xpath(Orangecrm.Firstname));
		name.click();
		name.sendKeys("Madhuri");
		WebElement middlename=driver.findElement(By.xpath(Orangecrm.midlename));
		middlename.click();
		middlename.sendKeys("Hiraman");
		WebElement lastname=driver.findElement(By.xpath(Orangecrm.lastname));
		lastname.click();
		lastname.sendKeys("Sarade");
		//WebElement photo=driver.findElement(By.xpath(Orangecrm.button));
        //photo.click();
        //photo.sendKeys("C:\\users\\kk\\OneDrive\\Pictures\\image_1.jpg");
		driver.findElement(By.xpath(Orangecrm.logindeatils)).click();
		WebElement username2=driver.findElement(By.xpath(Orangecrm.username1));
		username2.click();
		username2.sendKeys("Madhuri");
	    WebElement password=driver.findElement(By.xpath(Orangecrm.pass1));
		password.click();
		password.sendKeys("Aboli123");
		//WebElement confirmpass=driver.findElement(By.xpath(Orangecrm.confirmpass));
		//confirmpass.click();
		//confirmpass.sendKeys("Aboli123");
		driver.findElement(By.xpath(Orangecrm.save)).click();
		driver.findElement(By.xpath(Orangecrm.save1)).click();
		
		
		
		
		
		
		
		
		
	}

	
	
	
}
