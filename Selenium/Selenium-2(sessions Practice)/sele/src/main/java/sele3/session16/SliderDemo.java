package sele3.session16;


import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
            Actions act=new Actions(driver);

            //1. Locate Min Slider handle: //div[@id='slider-range']//span[1]
            WebElement minSlider=driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
            Point minBefore=minSlider.getLocation();
            //Point minBefore=null;
            System.out.println("[MIN SLIDER] Before: "+minBefore);

            //2. Move Min Slider right by 100px (xOffset=100, yOffset=0): act.dragAndDropBy(minSlider,100,0).perform();
            act.dragAndDropBy(minSlider, 150, 0).perform();
            System.out.println("[MIN SLIDER] After: "+minSlider.getLocation());

            //3. Locate Max Slider handle: //div[@id='slider-range']//span[2]
            WebElement maxSlider=driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
            System.out.println("[MAX SLIDER] Before: "+maxSlider.getLocation());

            //4. Move Max Slider left by 100px (negative xOffset=-100): act.dragAndDropBy(maxSlider,-100,0).perform();
            act.dragAndDropBy(maxSlider,-200,0).perform();
            System.out.println("[MAX SLIDER] After: "+maxSlider.getLocation());

        } finally {
        	Thread.sleep(3500);
            driver.quit();
        }
    }
}