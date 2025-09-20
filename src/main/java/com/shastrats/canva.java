package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class canva {
	
	public static void main(String[] args) {
		
		
		ChromeDriver driver=new ChromeDriver();
		//driver.get("https://chatgpt.com/");
		//WebElement e=driver.findElement(By.xpath("//p[@data-placeholder=\"Ask anything\"]"));
		//e.click();
		//e.sendKeys("Please provide Amazon shopping site link");
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9769111697523528247&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062237&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		WebElement e=driver.findElement(By.xpath("//input[@aria-label=\"Search Amazon.in\"]"));
		e.click();
		e.sendKeys("shoes for woman"+ Keys.ENTER);
		
		//WebElement e1=driver.findElement(By.xpath("aria-label=\"shoes for woman\""));
		//e1.click();
		WebElement e2=driver.findElement(By.xpath("//span[contains(text(),\"Puma\")]"));
		e2.click();
		WebElement e3=driver.findElement(By.xpath("//a[@href=\"/b/32702023031?node=32702023031&ld=AZINSOANavDesktop_T3&ref_=nav_cs_sell_T3\"]"));
        e3.click();
        driver.close();


		
		

		
		
		

		
		//driver.get("https://www.canva.com/en_in/");
		//WebElement e=driver.findElement(By.xpath("//a[@href=\"/en_in/login/\"]"));
		//e.click();
		//WebElement e1=driver.findElement(By.xpath("//button[@class=\"_5KtATA LQzFZw VgvqkQ _8ERLTg MCgm0w Z3nT2A LQzFZw VgvqkQ _4_iekA j34Zww aqbYPg _3FvZZg COAWQQ _7IvJg\"]"));
        //e1.click();
		//WebElement e2=driver.findElement(By.xpath("//input[@inputmode=\"email\"]"));
		//e2.click();
		//e2.sendKeys("abolisarade1234@gmail.com");		
		//WebElement e3=driver.findElement(By.xpath("//button[@type=\"submit\"]"));
		//e3.click();
		//WebElement e4=driver.findElement(By.xpath("//input[@placeholder=\"Enter code\"]"));
		//e4.click();
		//e4.sendKeys("");
		
		//WebElement e5=driver.findElement(By.xpath("//input[@placeholder=\"Search millions of templates\"]"));
		//e5.click();
		//e5.sendKeys("Ladakh");
		//WebElement e6=driver.findElement(By.xpath("//span[@class=\"Ka9auQ\"]"));
        //e6.click();
		//WebElement e7=driver.findElement(By.xpath("//div[@aria-label=\"Preview, Minimal Ladakh Off-road Biking Vlog YouTube Thumbnail, template\"]"));
         //e7.click();
		
		

		
		
 

		
		
		
		
	}

}
