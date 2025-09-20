package com.shastrats;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class testingshastrafileupload{
	
	public static void main(String[] args) {
		
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("https://helloskillio.com/file-upload-assignment/");
	     WebElement textbox=driver.findElement(By.name("fname"));
	     textbox.click();
	     textbox.sendKeys("Aboli");
	     WebElement file=driver.findElement(By.name("file"));
	     //File f=new File("C:\\Users\\kk\\eclipse-workspace\\Practice\\Files\\AboliSaradeResume (1).pdf");
	     file.sendKeys("C:\\\\Users\\\\kk\\\\eclipse-workspace\\\\Practice\\\\Files\\\\AboliSaradeResume (1).pdf");
	     file.clear();
	     
	     
		 
		 
		 
		 
		  
		 
		 
	}

}
