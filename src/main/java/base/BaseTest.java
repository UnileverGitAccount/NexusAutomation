package base;

import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;

import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.openqa.selenium.chrome.ChromeOptions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;
//import pageObjects.ProductDeatilPageElementsLBP;
import utils.Constants;


public class BaseTest {
	public static WebDriver driver;
	public ExtentSparkReporter sparkReporter;
	//public ExtentReports extent = new ExtentReports();
	public static ExtentReports extent = new ExtentReports();
	public static ExtentTest logger;



	@BeforeTest
	public void beforeTestMethod()
	{
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+ File.separator+"reports"+File.separator+"ExtentReport_" + timeStamp + ".html");
		//sparkReporter = new ExtentSparkReporter("index.html");
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		sparkReporter.config().setTheme(Theme.DARK);
		//extent.setSystemInfo("HostName", "RHELB");
		//extent.setSystemInfo("UserName", "root");
		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Automation tests results by Renu");
	}
		
/*	
	@BeforeMethod
	@Parameters("browser")
	public void beforeMethod(String browser, Method testMethod)
	{
		logger = extent.createTest(testMethod.getName());
		setupDriver(browser);
		driver.manage().window().maximize();
		driver.get(Constants.url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	 //uncomment this when code need to run thru testng.xml
*/
  	

	@BeforeMethod
	public void beforeMethod(Method testMethod)
	//public void beforeMethod()
	{
	//	extent = new ExtentReports();
		logger = extent.createTest(testMethod.getName());
		setupDriver("chrome");
		driver.manage().window().maximize();
		driver.get(Constants.url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	
    public void captureScreenshot() {
		String ss = ((TakesScreenshot)BaseTest.driver).getScreenshotAs(OutputType.BASE64);
		logger.pass("Passed Screenshot: Please click 'Base64 img' link present below", MediaEntityBuilder.createScreenCaptureFromBase64String(ss)
				.build());
    }
    
    //Generic wait
    public void waitForPageLoad(int timeoutInSeconds)
    {
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeoutInSeconds));
    }
	
	@AfterMethod
	public void afterMethod(ITestResult result) {
		if(result.getStatus()== ITestResult.FAILURE) {
			logger.log(Status.FAIL, MarkupHelper.createLabel(result.getName()+" - Test Case Failed", ExtentColor.RED));
			logger.log(Status.FAIL, MarkupHelper.createLabel(result.getThrowable()+" - Test Case Failed", ExtentColor.RED));
			captureScreenshot();
			}
		else if(result.getStatus() ==ITestResult.SKIP) {
			logger.log(Status.SKIP, MarkupHelper.createLabel(result.getName()+" - Test Case Skipped", ExtentColor.ORANGE));
		}
		else if(result.getStatus() == ITestResult.SUCCESS) {
			logger.log(Status.PASS, MarkupHelper.createLabel(result.getName()+" - Test Case Pass", ExtentColor.GREEN));}
		
		driver.quit();
	    //-> remov this line when you want to close browser
	}

	@AfterTest
	public void afterTest()
	{
		extent.flush();
	}


	public void setupDriver(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
	//		System.setProperty("webdriver.chrome.driver","C:\\Users\\WM563BM\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();  
			}
		else if(browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();}
	}
	
	
	public static void openNewTabForYopMail()
	{
		((JavascriptExecutor) driver).executeScript("window.open('https://yopmail.com/')");
	}
	
	public void moveToNextTab()
	{
		List<String> tabs = new ArrayList(driver.getWindowHandles());

        // Switch to the next tab (second tab in this case)
        driver.switchTo().window(tabs.get(1));
	}
	
	public String getTitle()
	{
        String title = driver.getTitle();
        return title;
	}
	
	public void moveToMainTab()
	{
		//close previous tab
		driver.close();
		List<String> tabs = new ArrayList(driver.getWindowHandles());

        // Switch to the next tab (second tab in this case)
        driver.switchTo().window(tabs.get(0));
	}
	
	
	public static void clickJSElement(WebElement element)
	{
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}
	
	//scroll into view
	public static void scrollIntoView(WebElement element)
	{
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
	}
	
	
	//scroll to bottom of page
     public static void scrollDownToBottom()
	 {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
	 }
		
     
 	//scroll to top of page
     public static void scrollToTop()
	 {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
	 }
		
     
	public static void switchToIframe(WebElement element)
	{
		driver.switchTo().frame(element);
	}
	
	//Scroll up by a fixed number of pixel
	public static void scrollUp()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(500, 0);");
	}
	
	//Scroll down by a fixed number of pixel
		public static void scrollDown()
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, 500);");
		}
	
		
	public static void navigateOutFromFrame()
	{
		driver.switchTo().defaultContent();
	}
	
	public void stringIsNotEmpty(WebElement ele, String heading, String value)
	{
		 if (ele.toString() != null && !ele.toString().isEmpty()) {
	            logger.pass("The "+heading+" has value as: "+value);
	        } else {
	        	logger.fail("The "+heading+" has no data corresponding to it");
	        }
	}
	
	public String createRandomString(int length)
	{
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        Random random = new Random();
        
        // Generate the random string
        String randomString = "";
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            randomString += characters.charAt(index);
        }
        return randomString;
	}
	
	
/*	public static boolean verifyElementIsVisible(String elementType, String element)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			switch(elementType)
			{
			case "XPATH":
				 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(element)));
				 return true;
			case "ID":
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(element)));
				return true;
				default:
					return false;
		}
        } catch (org.openqa.selenium.TimeoutException e) {
           return false;
        }
	}
	
	*/
	public static boolean verifyElementIsVisible(String elementType, String element)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			if(elementType.equals("XPATH"))
			{
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(element)));
				return true;
			}
			else if(elementType.equals("ID"))
			{
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(element)));
				return true;
			}
			else
					return false;
        } catch (org.openqa.selenium.TimeoutException e) {
           return false;
        }
	}
	
/*	public static void waitForElementVisibility(String elementType, String element)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			switch(elementType)
			{
			case "XPATH":
				 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(element)));
			case "ID":
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(element)));
				default:
					
		}
        } catch (org.openqa.selenium.TimeoutException e) {
           
        }
	}
	
	*/
	
	
	public void navigateToDesiredURL(String url)
	{
		logger.info("Step: Navigating to url: "+url);
		driver.navigate().to(url);
	} 
	
	public void navigateToPreviousTab()
	{
		driver.navigate().back();
	} 
	
	public boolean verifyElement1BelowEl2(WebElement el1, WebElement el2) {
            // Get the location of both elements
            Point location1 = el1.getLocation();
            Point location2 = el2.getLocation();

            // Get the y-coordinates
            int y1 = location1.getY();
            int y2 = location2.getY();

            // Check if element1 is below element2
            if (y1 > y2) {
                logger.pass("Element 1 is below Element 2.");
                return true;
            } else {
                logger.fail("Element 1 is not below Element 2.");
                return false;
            }
    }
	
	public void verifyElement1LeftToEl2(WebElement el1, WebElement el2) {
        // Get the location of both elements
        Point location1 = el1.getLocation();
        Point location2 = el2.getLocation();

        // Get the y-coordinates
        int x1 = location1.getX();
        int x2 = location2.getX();

        // Check if element1 is below element2
        if (x1 < x2) {
            logger.pass("Element 1 is left to Element 2.");
        } else {
            logger.fail("Element 1 is not left to Element 2.");
        }
}
	
	public void mouseHoverToElement(WebElement elementToHover)
	{
		Actions actions = new Actions(driver);
		actions.moveToElement(elementToHover).perform();
	}
	
	//Capitalize first word
	  public static String capitalizeWords(String input) {
	        String[] words = input.split(" ");
	        StringBuilder result = new StringBuilder();

	        for (String word : words) {
	            if (!word.isEmpty()) {
	                // Capitalize the first letter and append the rest of the word
	                result.append(Character.toUpperCase(word.charAt(0)))
	                      .append(word.substring(1))
	                      .append(" ");
	            } else {
	                // If the word is empty, just add a space
	                result.append(" ");
	            }
	        }

	        // Trim the final result to remove the trailing space
	        return result.toString().trim();
	    }
	
	
	
	
	//highlight element
	public void highlightElement(WebElement element) {
        for (int i = 0; i < 1; i++) {
            // Apply a border to the element
        	((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", element);
            try {
                Thread.sleep(500); // Pause to visualize the border
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // Remove the border
            ((JavascriptExecutor) driver).executeScript("arguments[0].style.border=''", element);
            try {
                Thread.sleep(500); // Pause to visualize the removal
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
	
	
	 // Explicit wait for visibility of element
    public WebElement waitForElementVisibility(WebElement locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.visibilityOf(locator));
    }  

    // Explicit wait for element to be clickable
    public WebElement waitForElementToBeClickable(WebElement locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Explicit wait for alert to be present
    public void waitForAlert(int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.alertIsPresent());
    }
    
  
    
    /*
     * To verify that a specific element is not displayed on the page
     * Parameters : ele - List of WebElements to be checked
     * Created By : Renu
     */
	public void verifyElementNotDisplayed(List<WebElement> ele)
	{
		logger.info("Step: Verifying that the element is not present on the page.");
		List<WebElement> eles = ele;
		boolean isNotVisible = eles.isEmpty() || !eles.get(0).isDisplayed();
		

        // Print result
        if (isNotVisible) {
        	Assert.assertTrue(isNotVisible, "Element is not visible");
        	logger.pass("Success: Element is not visible on the page as expected.");
        } else {
        	logger.fail("Failure: Element is visible on the page, but it should not be.");
        	logger.fail("Element is visible");
        }
	}
	
	
	 /*
     * Useful when comparing expected vs actual values.
     * Parameters : Strings to be matched
     * Created By : Renu
     */
	public void isSameText(String str1, String str2) {
		logger.info("Validating exact text match...");
		logger.info("Expected: [" + str1 + "]");
		logger.info("Actual: [" + str2 + "]");
		Assert.assertNotNull(str1, "First string is NULL!");
	    Assert.assertNotNull(str2, "Second string is NULL!");

	    Assert.assertEquals(
	            str1.trim(),
	            str2.trim(),
	            "Strings do not match! Expected: " + str1 + " but Found: " + str2
	    );
	    logger.info("Text matched successfully!");
	}
	
	
	/*
     * Verify UI element contains expected substring
     * Parameters : full text and expected text in String format
     * Created By : Renu
     */
	public void containsText(String fullText, String expectedText) {
		logger.info("Checking if text contains expected value...");
		logger.info("Full Text: [" + fullText + "]");
		logger.info("Expected to find: [" + expectedText + "]");
		Assert.assertNotNull(fullText, "Full text is NULL!");
	    Assert.assertNotNull(expectedText, "Expected text is NULL!");

	    try {
	        Assert.assertTrue(
	                fullText.contains(expectedText),
	                "Expected text '" + expectedText + "' was NOT found in: '" + fullText + "'"
	        );
	        logger.pass("Expected text found successfully!");

	    } catch (AssertionError e) {
	    	logger.fail("Expected text NOT found! " + e.getMessage());
	        throw e;
	    }
	}

}