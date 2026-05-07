package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;



public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    WebDriver driver;

    public Wrappers (WebDriver driver){
    this.driver = driver;
    }

    public void navigateTo (String url){
        driver.get(url);
    }
    public void enterText (By locator, String text){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).sendKeys(text);
    }
    public void practiceAutomation (By locator){
        long epochtime = System.currentTimeMillis();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        String texttoadd = "I want to be the best QA Engineer! " + epochtime;
        driver.findElement(locator).sendKeys(texttoadd);
        
    }
    public void expAutomation(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
    }
    public void checkBox(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        );

        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", element);
    }
    
    public void dropDown(By drop, By option) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    	 WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(drop));
    		 
    	 ((JavascriptExecutor) driver)
         .executeScript("arguments[0].scrollIntoView(true);", dropdown);

     dropdown.click();
    
     WebElement opt = wait.until(ExpectedConditions.visibilityOfElementLocated(option));
	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].click();", opt);  
	    System.out.println(driver.findElement(option).getText());
 }
    public void dateEnter (By locator){
        LocalDate setdate = LocalDate.now();
        LocalDate newdate = setdate.minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String finalDate = newdate.format(formatter);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));

        driver.findElement(locator).sendKeys(finalDate);
    }
    public void timeEnter(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));

       List <WebElement> times = driver.findElements(locator);
       times.get(0).sendKeys("07");
        times.get(0).sendKeys(Keys.TAB);
       times.get(1).sendKeys("30");

    }
    public void Submit(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
        System.out.println(driver.getCurrentUrl());

        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait2.until(ExpectedConditions.urlContains("Response"));
     

    }
    public void printsubmitMessage(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator);
       
        String message = driver.findElement(locator).getText();
        System.out.println(message);
        
    }
    }

