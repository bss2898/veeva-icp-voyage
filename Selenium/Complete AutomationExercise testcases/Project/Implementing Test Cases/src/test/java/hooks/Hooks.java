package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Hooks {

    public static WebDriver driver;
    public static WebDriverWait wait;
    @Before
    public void openBrowser(){
        driver=new ChromeDriver();
        wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://automationexercise.com/");
    }
    @After
    public void tearDown(){
        if(driver!=null)
        driver.quit();
    }
}
