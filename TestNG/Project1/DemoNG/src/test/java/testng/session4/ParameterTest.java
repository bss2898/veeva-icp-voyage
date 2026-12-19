package testng.session4;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Parameters;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;

import java.time.Duration;

public class ParameterTest {

    WebDriver driver;

    @BeforeClass
    @Parameters({"browser","URL"})
    public void setup(String browser,String URL) {

        switch(browser.toLowerCase()) {

            case "chrome":
                driver=new ChromeDriver();
                break;

            case "edge":
                driver=new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Invalid Browser");
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get(URL);
    }

    @Test(priority=1)
    public void testLogo() {

        boolean status=driver.findElement(By.cssSelector("img[alt='company-branding']")).isDisplayed();
        Assert.assertTrue(status);
        System.out.println("Logo Verified");
    }

    @Test(priority=2)
    public void testTitle() {

        String title=driver.getTitle();
        System.out.println("Page Title: "+title);
        Assert.assertTrue(title.contains("OrangeHRM"));
    }

    @Test(priority=3)
    public void testURL() {

        String URL=driver.getCurrentUrl();
        System.out.println("Current URL: "+URL);
        Assert.assertTrue(URL.contains("orangehrmlive.com"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}