package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class radiobutton {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.goibibo.com/flights/?utm_source=google&utm_medium=cpc&utm_campaign=DF-Brand-EM&utm_adgroup=Goibibo-Flight&utm_term=!SEM!DF!G!Brand!RSA&cmp=SEM|D|DF|G|Google-CPC-Brand|DF-Brand-EM|Goibibo-Flight|RSA%3e&gad_source=1&gad_campaignid=108599293&gbraid=0AAAAADrlxCcbTckFCvTlIJvPCWtzx-qL5&gclid=Cj0KCQjwm93DBhD_ARIsADR_DjGRepDBXwTma810xPPouNyROXOPaKgz-Y4QZfjylzhticNoJgHFry0aAmYqEALw_wcB");
	    WebElement w1=driver.findElement(By.xpath("//span[@class=\"logSprite icClose\"]"));
	    w1.click();
	    WebElement rbutton=driver.findElement(By.xpath("//p[contains(text(),\"Round-trip\")]"));
	    rbutton.click();
	    System.out.println(rbutton.isSelected());
        System.out.println(rbutton.isDisplayed());	    
        System.out.println(rbutton.isEnabled());
        System.out.println(rbutton.getTagName());
	    
	
	} 

	
	

}
