package com.shastrats;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Dynamictable {
	
	public static void main(String[] args) {
		
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		Actions action=new Actions(driver);
		WebElement scrol=driver.findElement(By.id("chrome-cpu"));
		action.scrollToElement(scrol).perform();

		List<WebElement> rows=driver.findElements(By.xpath("//table[@class=\"table table-striped\"]//tbody//tr"));
		int rowscount=rows.size();
		for(int r=1;r<rowscount;r++) {
			
			WebElement name=driver.findElement(By.xpath("//table[@class=\"table table-striped\"]//tbody//tr["+r+"]//td[1]"));
			if(name.getText().equals("Firefox"))
				
			{
				WebElement memory=driver.findElement(By.xpath("//td[contains(text(),\"Firefox\")]//following-sibling::td[contains(text(),\"%\")]"));
				String mecpu=memory.getText();
				
				WebElement yellowbar=driver.findElement(By.id("chrome-cpu"));
				String lastbar=yellowbar.getText();
				if(lastbar.contains(mecpu))
				{
					System.out.println("Equal");
					
				}
				else {
					
					System.out.println("Notequal");
				}
				break;
				
				

				 
			}
			
			
			
			
			
			
		}
		
		
		
		
		

		
		
		
		
		
	}

}
