package sele3.session18;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ExtensionsAndAdBlockDemo {

    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options=new ChromeOptions();

        //1. Point to your local .crx extension file: File crxFile=new File("C:\\automation\\extensions\\adblock.crx");
        //"C:\Users\bss\Desktop\AdLock.crx"
        File crxFile=new File("C:\\Users\\bss\\Desktop\\AdLock.crx");

        //2. Add the extension to ChromeOptions: options.addExtensions(crxFile);
        options.addExtensions(crxFile);
        //3. Launch ChromeDriver with the extension enabled: WebDriver driver=new ChromeDriver(options);
        WebDriver driver=new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://text-compare.com/");
            System.out.println("[EXTENSION] Loaded URL with extension active: "+driver.getTitle());
            Thread.sleep(4000);

        } finally {
            driver.quit();
        }
    }
}