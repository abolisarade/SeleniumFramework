package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class togelbutton {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");
		WebElement tob=driver.findElement(By.xpath("//h5[@class=\"et_pb_toggle_title\"]"));
		tob.click();
		//WebElement button6=driver.findElement(By.xpath("//a[@href=\"https://courses.ultimateqa.com/users/sign_in\"]"));
		//button6.getText();
		//button6.click();
		
		
		
	
	}
}
