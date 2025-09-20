package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselctor {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");
		//WebElement id=driver.findElement(By.cssSelector("#idExample"));
		//id.click();
		//WebElement clas=driver.findElement(By.cssSelector(".buttonClass"));
		//clas.click();
		WebElement at=driver.findElement(By.cssSelector("[name=\"button1\"]"));
		at.click();
		WebElement ca=driver.findElement(By.cssSelector("button[name=\"button1\"]"));
		ca.click();
		
		
		
		
		
		
	}

}
