package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.shastrats.AEhome1;

public class AELogin4 {
	
	@Test
	public void F() {
		AEhome1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    WebElement signup=AEhome1.driver.findElement(By.xpath("//a[@href=\"/login\"]"));
		signup.click();
		WebElement name=AEhome1.driver.findElement(By.name("name"));
		name.sendKeys("Ganapati");
		WebElement email=AEhome1.driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
	    email.sendKeys("ganpatimorya1@gmail.com");
	    WebElement button=AEhome1.driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]"));
	    button.click();
	    WebElement existmsg=AEhome1.driver.findElement(By.xpath("//p[contains(text(),\"Email Address already exist!\")]"));
		Boolean notvisible=existmsg.isDisplayed();
		Assert.assertEquals(true, notvisible);
		WebElement loginemail=AEhome1.driver.findElement(By.name("email"));
        loginemail.sendKeys("ganpatimorya1@gmail.com");		
        WebElement loginpass=AEhome1.driver.findElement(By.name("password"));
		loginpass.sendKeys("Ganu");
		WebElement loginbutton=AEhome1.driver.findElement(By.xpath("//button[@data-qa=\"login-button\"]"));
		loginbutton.click();
	}
	
	
	

}
