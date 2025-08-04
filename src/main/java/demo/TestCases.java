package demo;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    // TODO: Write Test Cases Here

     public void testCase01(){
     System.out.println("Start Test case: testCase01");
     driver.get("https:www.google.com");
     System.out.println("end Test case: testCase02");
     }

     public void testCase02(){
        System.out.println("Start Test case: testCase02_SearchTopic");
        driver.get("https://stackoverflow.com/");
         try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement acceptCookies = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[contains(text(),'Accept all cookies')]")));
        acceptCookies.click();
        System.out.println("Cookies accepted.");
    } catch (Exception e) {
        System.out.println("No cookie banner found.");
    }
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Python list comprehension");
        searchBox.submit();

        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

        List<WebElement> results = driver.findElements(By.cssSelector(".question-summary, .s-post-summary"));
        System.out.println("Search Results Found: " + results.size());
        for (WebElement result : results) {
            System.out.println("Result: " + result.getText().split("\n")[0]);
        }
        System.out.println("End Test case: testCase02_SearchTopic\n");
    }

    public void testCase03() {
        System.out.println("Start Test case: testCase03_TagFiltering");
        driver.get("https://stackoverflow.com/tags");
        WebElement tagInput = driver.findElement(By.id("tagfilter"));
        tagInput.sendKeys("javascript");

        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement tagLink = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//a[contains(@href,'/questions/tagged/javascript')]")));
    tagLink.click();

        List<WebElement> questions = driver.findElements(By.cssSelector(".s-post-summary"));
        System.out.println("Questions with 'javascript' tag: " + questions.size());
        for (WebElement q : questions) {
            System.out.println("Question: " + q.getText().split("\n")[0]);
        }

        System.out.println("End Test case: testCase03_TagFiltering\n");
    }

    public void testCase04() {
        System.out.println("Start Test case: testCase04_SortByScore");
        driver.get("https://stackoverflow.com/questions?tab=Votes");

        List<WebElement> questions = driver.findElements(By.cssSelector(".s-post-summary"));
        System.out.println("Top questions sorted by score:");
        for (int i = 0; i < Math.min(5, questions.size()); i++) {
            System.out.println(questions.get(i).getText().split("\n")[0]);
        }

        System.out.println("End Test case: testCase04_SortByScore\n");
    }



}
