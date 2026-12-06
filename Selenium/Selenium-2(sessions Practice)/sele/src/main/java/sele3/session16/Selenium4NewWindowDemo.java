package sele3.session16;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium4NewWindowDemo {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://the-internet.herokuapp.com/");
            System.out.println("[ORIGINAL] Title: "+driver.getTitle());

            //1. Open a new TAB using Selenium 4 command and load SauceDemo: driver.switchTo().newWindow(WindowType.TAB);
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://www.saucedemo.com/");
            System.out.println("[NEW TAB] Title: "+driver.getTitle());

            //2. Open a new WINDOW using Selenium 4 command and load BlazeDemo: driver.switchTo().newWindow(WindowType.WINDOW);
            driver.switchTo().newWindow(WindowType.WINDOW);
            Thread.sleep(3700);
            driver.get("https://blazedemo.com/");
            System.out.println("[NEW WINDOW] Title: "+driver.getTitle());

            //3. Print total open windows/tabs: driver.getWindowHandles().size()
            System.out.println("[TOTAL OPEN] Handles Count: "+driver.getWindowHandles().size());

        } finally {
            driver.quit();
        }
    }
}