package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Testcase1registeruser {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
		
		driver.get("http://automationexercise.com");
		driver.manage().window().maximize();
		WebElement Homepage=driver.findElement(By.xpath("//a[@href=\"/\"and@style=\"color: orange;\"]"));
		Boolean h=Homepage.isDisplayed();
		Assert.assertEquals(h, true);
		WebElement login=driver.findElement(By.xpath("//a[contains(text(),\" Signup / Login\")]"));
	    login.click();
	    WebElement newuserform=driver.findElement(By.className("signup-form"));
	    System.out.println(newuserform.isDisplayed());
	    WebElement name=driver.findElement(By.name("name"));	
	    name.click();
	    name.sendKeys("GaneshPakhale.");
	    WebElement emailad=driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
	    emailad.click();
	    emailad.sendKeys("gaaneshpakhale5055@gmail.com");
	    WebElement signupbutton=driver.findElement(By.xpath("//button[contains(text(),\"Signup\")]"));
	    signupbutton.click();
	    WebElement enternewaccount=driver.findElement(By.xpath("//parent::h2//b"));
	    System.out.println(enternewaccount.isDisplayed());
	    WebElement titlerb=driver.findElement(By.name("title"));
	    titlerb.click();
	    WebElement password=driver.findElement(By.id("password"));
	    password.click();
	    password.sendKeys("Dambo");
	    WebElement dob=driver.findElement(By.id("days"));
	    dob.click();
	    Select select=new Select(dob);
	    select.selectByIndex(10);
	    WebElement month=driver.findElement(By.name("months"));
	    month.click();
	    Select select1=new Select(month);
	    select1.selectByIndex(8);
	    WebElement year=driver.findElement(By.id("years"));
	    year.click();
	    Select select2=new Select(year);
	    select2.selectByIndex(22);
	   WebElement newslattercheckbox=driver.findElement(By.id("newsletter"));
	    newslattercheckbox.click();
	    WebElement receivecheckbox=driver.findElement(By.name("optin"));
	    receivecheckbox.click();
        WebElement firstname=driver.findElement(By.id("first_name"));
	    firstname.click();
	    firstname.sendKeys("Dambo");
	    WebElement lastname=driver.findElement(By.id("last_name"));
	    lastname.click();
	    lastname.sendKeys("Pakhale");
	    WebElement company=driver.findElement(By.id("company"));
	    company.click();
	    company.sendKeys("Mobigic");
	    WebElement add1=driver.findElement(By.name("address1"));
	    add1.click();
	    add1.sendKeys("Aundh");
	    WebElement add2=driver.findElement(By.name("address2"));
	    add2.click();
	    add2.sendKeys("PimpleGurav");
	    WebElement country=driver.findElement(By.id("country"));
	    Select select3=new Select(country);
	    select3.selectByIndex(0);
	   WebElement state=driver.findElement(By.id("state"));
	    state.click();
	    state.sendKeys("Maharastra");
	    WebElement city =driver.findElement(By.id("city"));
	    city.click();
	    city.sendKeys("Pune");
	    WebElement zip =driver.findElement(By.id("zipcode"));
	    zip.click();
	    zip.sendKeys("411057");
	    WebElement phonenumber =driver.findElement(By.id("mobile_number"));
	    phonenumber.click();
	    phonenumber.sendKeys("8975647076");
	    WebElement createaccount=driver.findElement(By.xpath("//button[contains(text(),\"Create Account\")]"));
	    createaccount.click();
	    WebElement accountcreated =driver.findElement(By.xpath("//parent::h2//b"));
	    System.out.println(accountcreated.isDisplayed());
	    WebElement continu=driver.findElement(By.xpath("//a[contains(text(),\"Continue\")]"));
	    continu.click();
	    WebElement deleteaccount=driver.findElement(By.xpath("//a[@href=\"/delete_account\"]"));
	    deleteaccount.click();
	    WebElement accountdeleted=driver.findElement(By.xpath("//parent::h2//b"));
	    System.out.println(accountdeleted.isDisplayed());
	    WebElement continu1=driver.findElement(By.xpath("//a[contains(text(),\"Continue\")]"));
	    continu1.click();
	    driver.quit();


	    
	    
	    
	    
	    
	    
	    
	
	}
	
	

	
	
	
}
