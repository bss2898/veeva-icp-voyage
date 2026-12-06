package sele3.session18;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeOptionsMiscDemo {

    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options=new ChromeOptions();

        //1. Hide "Chrome is being controlled by automated test software" banner:
        options.setExperimentalOption("excludeSwitches",new String[]{"enable-automation"});

        //2. Launch browser in Incognito mode: options.addArguments("--incognito");
        options.addArguments("--incognito");
        //3. Pass options into ChromeDriver: WebDriver driver=new ChromeDriver(options);
        WebDriver driver=new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://www.saucedemo.com/");
            System.out.println("[CHROME OPTIONS] Incognito Title: "+driver.getTitle());
            Thread.sleep(3000);

        } finally {
        	Thread.sleep(2900);	
            driver.quit();
        }
    }
}