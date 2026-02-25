package com.testingwithmaven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class testmaven {

    public static void main(String[] args) throws InterruptedException {

        // Setup driver automatically
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // 1. Open website
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();

        // 2. Enter username
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("student");

        // 3. Enter password
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("Password123");

        // 4. Click login
        WebElement loginBtn = driver.findElement(By.id("submit"));
        loginBtn.click();

        Thread.sleep(2000); // wait to load page

        // 5. Verify login success
        if(driver.getCurrentUrl().contains("logged-in-successfully")) {
            System.out.println("LOGIN SUCCESS");
        } else {
            System.out.println("LOGIN FAILED");
        }

        // 6. Close browser
        driver.quit();
    }
}

