package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");
		WebElement w=driver.findElement(By.xpath("//option[@value=\"volvo\"]"));
		w.click();
        Select select=new Select(w);
        select.selectByIndex(1);

		
	}

}
