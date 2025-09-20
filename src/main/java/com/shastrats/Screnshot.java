package com.shastrats;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screnshot {
	
	public static void main(String[] args) throws IOException {
		 
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");
		WebElement service=driver.findElement(By.xpath("//a[@href=\"https://ultimateqa.com/consulting/\"]"));
		File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotFile , new File("C:\\Users\\kk\\eclipse-workspace\\Prac"
				+ "tice\\screenshot.png"));
		WebElement text=driver.findElement(By.id("button1"));
		File screenshotte = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotFile , new File("C:\\Users\\kk\\eclipse-workspace\\Prac"
				+ "tice\\textscreenshot.png"));
		
		
		 
		
	}
	
	

}
