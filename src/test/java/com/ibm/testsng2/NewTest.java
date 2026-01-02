package com.ibm.testsng2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ibm.test.utility.Baseclass;

public class NewTest extends Baseclass{
 static Select sl;
 static Actions a;
 static WebDriverWait w;
	  public void catagory_select() {
		  
//		  a=new Actions(driver);
//		  a.moveToElement(driver.findElement(By.xpath("//*[@id=\"nav-link-groceries\"]/a"))).perform();
//		  driver.findElement(By.xpath("//*[@id=\"nav-flyout-groceries\"]/div[2]/div[1]/a[2]/div/img")).click();
		  
		  sl=new Select(driver.findElement(By.id("searchDropdownBox")));
		  sl.selectByValue("search-alias=furniture");
		  driver.findElement(By.id("nav-search-submit-button")).submit();
		  
		  
	  }
	
	
	
	
	@Test
 
  public void f() {
		catagory_select();
		w=new WebDriverWait(driver,Duration.ofSeconds(30));
	JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement element=driver.findElement(By.xpath("//*[@id=\"p_85-title\"]/span"));
	    js.executeScript("arguments[0].scrollIntoView();", element);
	    driver.findElement(By.id("a-autoid-5")).click();
	    w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"anonCarousel3\"]/ol/li[6]")));
	    driver.findElement(By.xpath(" w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(\"//*[@id=\\\"anonCarousel3\\\"]/ol/li[6]\")));")).click();
	    WebElement element2=driver.findElement(By.xpath("//*[@id=\"a-autoid-11\"]"));
	    js.executeScript("arguments[0].scrollIntoView();", element2);  
	    String s1=driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]")).getText();
		List<WebElement> li=driver.findElements(By.id("add-to-cart-button"));
		li.get(li.size()-1).click();
	    w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"NATC_SMART_WAGON_CONF_MSG_SUCCESS\"]/h1")));
	    String s=driver.findElement(By.xpath("//*[@id=\"NATC_SMART_WAGON_CONF_MSG_SUCCESS\"]/h1")).getText();
	    String s2=driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]")).getText();
	      
	      	      Assert.assertNotEquals(s1, s2);
	      Assert.assertEquals(s,"Added to cart");
     
	//	driver.findElement(By.xpath("//*[@id=\"e3332507-90b1-423a-b418-482e41859559\"]/div/div/span/div/div/div[2]/span/a/div/img")).click();
	
		
		
  }
}
