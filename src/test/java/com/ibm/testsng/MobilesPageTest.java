package com.ibm.testsng;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ibm.test.utility.Baseclass;

public class MobilesPageTest extends Baseclass {
	 static Select sl;
	 static Actions a;
	 static WebDriverWait w;
  public void catagory_select() {
	  a=new Actions(driver);
	  w=new WebDriverWait(driver,Duration.ofSeconds(35));
	  
	  sl=new Select(driver.findElement(By.id("searchDropdownBox")));
	  sl.selectByValue("search-alias=electronics");
	  driver.findElement(By.id("nav-search-submit-button")).submit();
	  
	  
  }
  
  @Test
  public void catgory_electronics() {
	  catagory_select();
	  JavascriptExecutor js=(JavascriptExecutor)driver;
	  driver.findElement(By.xpath("//*[@id=\"a-page\"]/div[1]/div[2]/div[3]/div[2]/div/div/div/div[2]/div/div/div/div/div[3]/a")).click();
	  driver.findElement(By.xpath("//*[@id=\"anonCarousel1\"]/ol/li[6]/div/div/a/div[1]")).click();
     // a.moveToElement(driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]"))).click();
     // a.scrollToElement(driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]"))).click();
	  WebElement element=driver.findElement(By.xpath("//*[@id=\"a-autoid-14\"]/span"));
	  js.executeScript("arguments[0].scrollIntoView();", element);
	  String s1=driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]")).getText();
	  List<WebElement> li=driver.findElements(By.id("add-to-cart-button"));
	  li.get(li.size()-1).click();
      w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"NATC_SMART_WAGON_CONF_MSG_SUCCESS\"]/h1")));
      String s=driver.findElement(By.xpath("//*[@id=\"NATC_SMART_WAGON_CONF_MSG_SUCCESS\"]/h1")).getText();
      String s2=driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]")).getText();
      
      
      Assert.assertNotEquals(s1, s2);
      Assert.assertEquals(s,"Added to cart");
      
  }
  @Test
  public void catgory_electronics2() {
	  catagory_select();
	  JavascriptExecutor js=(JavascriptExecutor)driver;
	  WebElement element=driver.findElement(By.xpath("//*[@id=\"a-page\"]/div[1]/div[2]/div[3]/div[3]/div/div/div/div[1]/a/span"));
	    js.executeScript("arguments[0].scrollIntoView();", element);
       driver.findElement(By.xpath("//*[@id=\"anonCarousel2\"]/ol/li[1]/div/div/a")).click();
       WebElement element2=driver.findElement(By.xpath("//*[@id=\"a-autoid-14\"]/span"));
 	  js.executeScript("arguments[0].scrollIntoView();", element2);
	  String s1=driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]")).getText();
	  List<WebElement> li=driver.findElements(By.id("add-to-cart-button"));
	  li.get(li.size()-1).click();
      w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"NATC_SMART_WAGON_CONF_MSG_SUCCESS\"]/h1")));
      String s=driver.findElement(By.xpath("//*[@id=\"NATC_SMART_WAGON_CONF_MSG_SUCCESS\"]/h1")).getText();
      String s2=driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]")).getText();
      
      
      Assert.assertNotEquals(s1, s2);
      Assert.assertEquals(s,"Added to cart");
  }
}
