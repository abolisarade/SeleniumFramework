package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.*;
public class ultimatesite {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");
		//WebElement button=driver.findElement(By.xpath("//button[@id=\"button1\"]"));
		//button.click();
		//driver.navigate().back();
		//driver.navigate().forward();
		//WebElement button1=driver.findElement(By.id("idExample"));
		//System.out.println(button1.getText());
		//button1.click();
		//WebElement lt=driver.findElement(By.linkText("Click me using this link text!"));
		//lt.click();
		 //WebElement button2=driver.findElement(By.className("buttonClass"));
		 //System.out.println(button2.getText());
		 //button2.click();
		//WebElement button3=driver.findElement(By.name("button1"));
	     //System.out.println(button3.getText());
	     //button3.click();
	     //WebElement button4=driver.findElement(By.xpath("//a[@class=\"et_pb_button et_pb_promo_button\"]"));
	     //button4.click();
	     //WebElement link=driver.findElement(By.id("simpleElementsLink"));
	     //link.click();
		  //WebElement icon=driver.findElement(By.xpath("//span[@class=\"et-waypoint et_pb_animation_top et_pb_animation_top_tablet et_pb_animation_top_phone et-pb-icon\"]\r\n"+ ""));
		  //icon.click();
		//WebElement tb=driver.findElement(By.xpath("//input[@type=\"text\"]"));
		//tb.click();
		//tb.sendKeys("GOOD Going");
		//tb.clear();
		//WebElement tb1=driver.findElement(By.xpath("//input[@placeholder=\"Email Address\"]"));
		//tb1.click();
		//tb1.sendKeys("abolisarade1234@gmail.com");
		//WebElement button5=driver.findElement(By.name("et_builder_submit_button"));
        //button5.click();		
      
        WebElement rb=driver.findElement(By.xpath("//input[@value=\"female\"]"));
		rb.click();
		//WebElement chb=driver.findElement(By.xpath("//input[@value=\"Car\"]"));
		//chb.click();
		//WebElement dp=driver.findElement(By.xpath("//input[@value=\"Car\"]"));
		//dp.click();
		
		WebElement tob=driver.findElement(By.xpath("//h5[@class=\"et_pb_toggle_title\"]"));
		tob.click();
		WebElement button6=driver.findElement(By.xpath("//a[@href=\"https://courses.ultimateqa.com/users/sign_in\"]"));
		button6.getText();
		button6.click();
	   //System.out.println(button6.getAttribute("href"));	
	    driver.close();


				
		
	}

}

