package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class UltimateQA1 {
	
	static ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void Aultimateqa() {
		
		driver.get("https://ultimateqa.com/automation");
		
	}
	
	@BeforeClass
	public void Bmaximize() {
		
		
		
	}
	
	@Test(description="First Element")
	public void Celement1() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement Element1=driver.findElement(By.xpath("//a[@href=\"../complicated-page\"]"));
		Element1.click();
		WebElement button1=driver.findElement(By.xpath("//a[@class=\"et_pb_button et_pb_button_0 et_pb_bg_layout_light\"]"));
		button1.click();
		WebElement button2=driver.findElement(By.xpath("//a[@class=\"et_pb_button et_pb_button_11 et_pb_bg_layout_light\"]"));
	    button2.click();
	    WebElement socialM=driver.findElement(By.xpath("//li[@class=\"et_pb_social_media_follow_network_9 et_pb_social_icon et_pb_social_network_link  et-social-facebook\"]"));
	    socialM.click();
	    driver.navigate().back();
	    WebElement togglebutton=driver.findElement(By.xpath("//span[@id=\"A_toggle\"]"));
	    togglebutton.click();
	    driver.navigate().back();
	}

}
