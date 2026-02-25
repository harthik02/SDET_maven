package com.testingwithmaven;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class saucedemoaddtocart {
	@Test
public void addtocart() throws InterruptedException {
	        WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			driver.findElement(By.id("user-name")).sendKeys("standard_user");
			driver.findElement(By.id("password")).sendKeys("secret_sauce");
			driver.findElement(By.id("login-button")).click();
			Thread.sleep(5000);
			
			WebElement myweb1= driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
			myweb1.click();
			Thread.sleep(2000);
			
			WebElement myweb2= driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
			myweb2.click();
			Thread.sleep(2000);
			
			WebElement myweb3= driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
			myweb3.click();
			Thread.sleep(2000);
			
			WebElement addtocart = driver.findElement(By.className("shopping_cart_link"));
			addtocart.click();

			
			Thread.sleep(2000);
			
			WebElement checkout= driver.findElement(By.id("checkout"));
			checkout.click();
			Thread.sleep(2000);
			
			WebElement fname= driver.findElement(By.id("first-name"));
			fname.sendKeys("harthik");
			Thread.sleep(1000);
			WebElement lname= driver.findElement(By.id("last-name"));
			lname.sendKeys("durishetti");
			Thread.sleep(1000);
			WebElement pcode= driver.findElement(By.id("postal-code"));
			pcode.sendKeys("133726");
			Thread.sleep(1000);
			WebElement contin= driver.findElement(By.id("continue"));
			contin.click();
			Thread.sleep(2000);
			WebElement fin= driver.findElement(By.id("finish"));
			fin.click();
			
			Thread.sleep(2000);
			driver.quit();
	}

	}

