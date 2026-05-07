package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
@Test
    public void testCase01() {
        Wrappers obj = new Wrappers(driver);
        obj.navigateTo("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
    
        obj.enterText(By.xpath("(//input[@type='text'])[1]"), "Crio Learner");


        obj.practiceAutomation(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[2]/div/div/div[2]/div/div[1]/div[2]/textarea") );
     
        
        obj.expAutomation(By.xpath("(//span[contains(text(),'Automation Testing?')]//ancestor::div[@role='listitem']//div[@role='radio'])[2]"));

        obj.checkBox(By.xpath("(//div[@role='checkbox'])[1]"));
        obj.checkBox(By.xpath("(//div[@role='checkbox'])[2]"));
        obj.checkBox(By.xpath("(//div[@role='checkbox'])[4]"));
        
        try {
			obj.dropDown(By.xpath("//span[contains(text(),'How should you be addressed?')]/ancestor::div[@role='listitem']//span[contains(text(),'Choose')]"), By.xpath("//div[@role='option' and @data-value='Ms']"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    
    
        obj.dateEnter(By.xpath("//input[@type='date']"));

        obj.timeEnter(By.xpath("(//div[contains(text(),'Time')]/ancestor::div[@role='listitem']//input)"));

        
        obj.Submit(By.xpath("//div[@role='button' and .//span[text()='Submit']]"));

        
        obj.printsubmitMessage(By.xpath("//div[contains(text(),'Thanks for your response')]"));
        
    }

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();
        
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage"); 

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }

}