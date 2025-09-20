package com.test.homepage;
import org.openqa.selenium.chrome.ChromeDriver;

import com.pages.Loginorangecrm;

public class Loginorangecrmtest {
	
	public static void main(String[] args) {
		
	ChromeDriver driver=new ChromeDriver();
	driver.get(Loginorangecrm.homepageurl);
	
	
	}

}
