package com.testingwithmaven;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


import io.github.bonigarcia.wdm.WebDriverManager;

public class yahooLogin {
	public static void main(String[] args) throws InterruptedException {
	 WebDriverManager.chromedriver().setup();
      WebDriver driver = new ChromeDriver();
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

     driver.get("https://login.yahoo.com");
	WebElement username = driver.findElement(By.id("login-username"));
	username.sendKeys("Harthik20022");
	username.sendKeys(Keys.ENTER);
	Thread.sleep(2000);

	WebElement pass= driver.findElement(By.id("login-passwd"));
	pass.sendKeys("Hemanth@2002");
	pass.sendKeys(Keys.ENTER);
	
    //String parent = driver.getWindowHandle();
	WebElement mailbox = wait.until(
	        ExpectedConditions.elementToBeClickable(By.id("ybarMailLink")));
	mailbox.click();

	// wait for mail UI to fully load
	wait.until(ExpectedConditions.urlContains("mail.yahoo.com"));
	wait.until(ExpectedConditions.presenceOfElementLocated(
	        By.cssSelector("[data-test-id='virtual-list']")));

	// now click compose
	WebElement newmail = wait.until(
	        ExpectedConditions.elementToBeClickable(
	                By.cssSelector("[data-test-id='compose-button']")));

	newmail.click();

	//Thread.sleep(10000);
	/*wait.until(d -> d.getWindowHandles().size() > 1);

	Set<String> allwindows= driver.getWindowHandles();
	for(String handle : allwindows ) {
		if(!handle.equals(parent)) {
			driver.switchTo().window(handle);
		}
	}
	WebElement newmail = wait.until(
	        ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test-id='compose-button']")));
	newmail.click();
	Thread.sleep(5000);*/
	driver.quit();
	
	}
}