package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class button {
	
	public static void main(String[] args) {
		
		
		
		ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.orangecrm.com/");
        WebElement button=driver.findElement(By.xpath("//a[@href=\"/orange-crm-pricing.php\"]"));
        //button.click();
        System.out.println(button.getText());
        //System.out.println( button.isDisplayed());
        System.out.println(button.isEnabled());
        //System.out.println(button.getAttribute(""));
        	}
	

}

