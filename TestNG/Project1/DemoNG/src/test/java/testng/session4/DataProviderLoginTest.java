package testng.session4;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DataProviderLoginTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
    }

    @DataProvider(name="loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"Admin","admin123"},
                {"InvalidUser","wrong123"}
        };
    }

    @Test(dataProvider="loginData")
    public void testLogin(String username,String password) {

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        if(username.equals("Admin")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
            System.out.println("Valid Login Passed");
        }
        else {
            Assert.assertTrue(driver.getCurrentUrl().contains("login"));
            System.out.println("Invalid Login Verified");
        }
    }

    @org.testng.annotations.AfterClass
    public void tearDown() {
        driver.quit();
    }
}