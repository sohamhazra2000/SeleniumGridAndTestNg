package com.ibm.test.utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class Baseclass {
	
	 static protected WebDriver driver;
	
  @BeforeSuite
  public void setup() {
	  driver=new EdgeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	  
  }
  
  
  @BeforeMethod
  public void setupinisilisation() {
	  driver.get("https://www.amazon.in/");
	
  }
  
  @AfterMethod
  public void after_mclose() {
	//  driver.close();
	 // driver.navigate().to("https://www.amazon.in/");
  }
  
  @AfterSuite
  public void  e_quit() {
	//  driver.quit();
  }
}
