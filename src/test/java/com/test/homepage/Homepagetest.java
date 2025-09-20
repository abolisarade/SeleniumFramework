package com.test.homepage;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import com.pages.Homepage;

public class Homepagetest {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		//System.out.println(Homepage.);
		driver.get(Homepage.homepageURL);
		driver.findElement(By.xpath(Homepage.Homepagebutton)).click();
		
		
		
		
	}

}
