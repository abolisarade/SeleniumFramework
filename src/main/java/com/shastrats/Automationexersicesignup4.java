package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import com.shastrats.AutomationExerciseHome1;

public class Automationexersicesignup4 {
	
	
	@Test
	public void F() {
		AutomationExerciseHome1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement signup=AutomationExerciseHome1.driver.findElement(By.xpath("//a[@href=\"/login\"]"));
		signup.click();
		WebElement name=AutomationExerciseHome1.driver.findElement(By.name("name"));
		name.sendKeys("Ganapati");
		WebElement email=AutomationExerciseHome1.driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
	    email.sendKeys("ganpatimorya1@gmail.com");
	    WebElement button=AutomationExerciseHome1.driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]"));
	    button.click();
	    WebElement title=AutomationExerciseHome1.driver.findElement(By.name("title"));
	    title.click();
	    WebElement Pass=AutomationExerciseHome1.driver.findElement(By.id("password"));
	    Pass.sendKeys("Ganu");
	    WebElement Days= AutomationExerciseHome1.driver.findElement(By.id("days"));
	    Select select=new Select(Days);		
	    select.selectByIndex(1);
	    WebElement Month=AutomationExerciseHome1.driver.findElement(By.id("months"));
	    Select select1=new Select(Month);
	    select1.selectByIndex(4);
	    WebElement Year=AutomationExerciseHome1.driver.findElement(By.id("years"));
	    Select select2=new Select(Year);
	    select2.selectByIndex(3);
	    WebElement checkbox=AutomationExerciseHome1.driver.findElement(By.id("newsletter"));
	    checkbox.click();
	    WebElement firstname=AutomationExerciseHome1.driver.findElement(By.id("first_name"));
	    firstname.sendKeys("Ganpati");
	    WebElement Lastname=AutomationExerciseHome1.driver.findElement(By.id("last_name"));
	    Lastname.sendKeys("Morya");
	    WebElement Compnay=AutomationExerciseHome1.driver.findElement(By.id("company"));
	    Compnay.sendKeys("Earth");		
	    WebElement Add=AutomationExerciseHome1.driver.findElement(By.id("address1"));
	    Add.sendKeys("Mumbai");
	    WebElement Add2=AutomationExerciseHome1.driver.findElement(By.id("address2"));
	    Add2.sendKeys("Navi Mumbai");
	    WebElement State=AutomationExerciseHome1.driver.findElement(By.id("state"));
	    State.sendKeys("Maharashtra");
	    WebElement City=AutomationExerciseHome1.driver.findElement(By.id("city"));
	    City.sendKeys("Nerul");
	    WebElement Zipcode=AutomationExerciseHome1.driver.findElement(By.id("zipcode"));
	    Zipcode.sendKeys("4000706");
	    WebElement Mobilenumber=AutomationExerciseHome1.driver.findElement(By.id("mobile_number"));
	    Mobilenumber.sendKeys("9322962294");
	    WebElement createbutton=AutomationExerciseHome1.driver.findElement(By.xpath("//button[contains(text(),\"Create Account\")]"));
	    createbutton.click();
	}

}
    