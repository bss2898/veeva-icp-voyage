package sele3.session17;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsActionsDemo {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://testautomationpractice.blogspot.com/");

            //1. Typecast WebDriver to JavascriptExecutor: JavascriptExecutor js=(JavascriptExecutor)driver;
            JavascriptExecutor js=(JavascriptExecutor)driver;

            //2. Locate Name input box: By.id("name")
            WebElement nameInput=driver.findElement(By.id("name"));

            //3. Enter text using JS setAttribute() instead of sendKeys(): js.executeScript("arguments[0].setAttribute('value','SDET User')",nameInput);
            js.executeScript("arguments[0].setAttribute('value','SDET userrr')", nameInput);
            System.out.println("[JS INPUT] Value Set: "+nameInput.getDomProperty("value"));

            //4. Locate Male radio button: By.id("male")
            WebElement maleRadio=driver.findElement(By.id("male"));

            //5. Click radio button using JS click(): js.executeScript("arguments[0].click()",maleRadio);
            js.executeScript("arguments[0].click()",maleRadio);
            
            System.out.println("[JS CLICK] Male Radio Selected: "+maleRadio.isSelected());

        } finally {
        	Thread.sleep(3590);
            driver.quit();
        }
    }
}