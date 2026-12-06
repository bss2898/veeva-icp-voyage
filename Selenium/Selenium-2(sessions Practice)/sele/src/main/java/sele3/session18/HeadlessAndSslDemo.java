package sele3.session18;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessAndSslDemo {

    public static void main(String[] args) throws InterruptedException {
        //1. Create ChromeOptions instance: ChromeOptions options=new ChromeOptions();
        ChromeOptions options=new ChromeOptions();

        //2. Enable modern headless mode: options.addArguments("--headless=new");
        options.addArguments("--headless=new");
        //3. Bypass invalid/expired SSL certificates: options.setAcceptInsecureCerts(true);
        options.setAcceptInsecureCerts(true);
        //4. Pass options into ChromeDriver constructor: WebDriver driver=new ChromeDriver(options);
        WebDriver driver=new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://expired.badssl.com/");
            System.out.println("[HEADLESS + SSL] Page Title: "+driver.getTitle());

            if(driver.getTitle().equals("expired.badssl.com")) {
                System.out.println("[PASS] Expired SSL bypassed successfully in headless mode.");
            } else {
                System.out.println("[FAIL] SSL certificate was not accepted.");
            }

        } finally {
        	Thread.sleep(2990);
            driver.quit();
        }
    }
}