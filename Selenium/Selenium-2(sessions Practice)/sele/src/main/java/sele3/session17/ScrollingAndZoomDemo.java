package sele3.session17;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingAndZoomDemo {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://testautomationpractice.blogspot.com/");
            JavascriptExecutor js=(JavascriptExecutor)driver;

            //1. Scroll down by 1000 pixels: js.executeScript("window.scrollBy(0,1000)","");
            //Capture current Y offset: js.executeScript("return window.pageYOffset;")
            js.executeScript("window.scrollBy(0,1000)","");
            System.out.println("[SCROLL PIXELS] Y Offset: "+js.executeScript("return window.pageYOffset"));
            
            Thread.sleep(1500);

            //2. Scroll until 'Pagination Web Table' heading is in view: //h2[text()='Pagination Web Table']
            WebElement tableHeading=driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));
            js.executeScript("arguments[0].scrollIntoView();",tableHeading);
            System.out.println("[SCROLL ELEMENT] Y Offset: "+js.executeScript("return window.pageYOffset;"));
            Thread.sleep(1500);

            //3. Scroll to the bottom of the page:
            js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
            System.out.println("[SCROLL BOTTOM] Y Offset: "+js.executeScript("return window.pageYOffset;"));
            Thread.sleep(1500);

            //4. Scroll back to the top of the page: js.executeScript("window.scrollTo(0,0)");
            System.out.println("[SCROLL TOP] Y Offset: "+js.executeScript("return window.pageYOffset;"));
            Thread.sleep(1500);

            //5. Set page zoom level to 50%, pause, then restore to 100%:
            js.executeScript("document.body.style.zoom='50%'");
            System.out.println("[ZOOM] Zoom set to 50%.");
            Thread.sleep(2000);

            js.executeScript("document.body.style.zoom='100%'");
            System.out.println("[ZOOM] Zoom restored to 100%.");

        } finally {
            driver.quit();
        }
    }
}