package com.shastrats;

import java.net.http.WebSocket;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Calender {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
		//firstdate
	    WebElement firstdate=driver.findElement(By.id("first_date_picker"));
	    firstdate.click();
	    String oldmonth="August 2026";
	    while (!driver.findElement(By.xpath("//div[@class=\"ui-datepicker-title\"]")).getText().contains(oldmonth)) 
	    {
	        //driver.findElement(By.xpath("//a[@title=\"Prev\"]")).click();
	    	driver.findElement(By.xpath("//a[@title=\"Next\"]")).click();

	    
	    }
	    WebElement date=driver.findElement(By.xpath("//td[@data-handler=\"selectDay\"]//a[contains(text(),\"10\")]"));
	    date.click();

	     
	     WebElement Thirddate=driver.findElement(By.id("third_date_picker"));
	     Thirddate.click();
	     WebElement month=driver.findElement(By.xpath("//select[@class=\"ui-datepicker-month\"]"));
	     month.click();
	     Select sa=new Select(month);
	     
	     
	     
	     WebElement year=driver.findElement(By.xpath("//select[@class=\"ui-datepicker-year\"]"));
	     year.click();
	     Select sa1=new Select(year);
	     sa1.selectByValue("2025");
	     WebElement date3=driver.findElement(By.xpath("//td[@class=\" ui-datepicker-days-cell-over  ui-datepicker-today\"]//a"));
	     date3.click();
	     
	     WebElement fith=driver.findElement(By.id("fourth_date_picker"));
	     fith.click();
	     fith.sendKeys("25/08/2025");
	     
	     
	     
	    
	     
	 
	    
	    
	    
	    
	    
	}
}
