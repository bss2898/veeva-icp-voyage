package sele3.session16;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActionsDemo {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://text-compare.com/");
            Actions act=new Actions(driver);

            //1. Enter text into the first textarea: By.id("inputText1")
            WebElement box1=driver.findElement(By.id("inputText1"));
            box1.sendKeys("Welcome to Selenium SDET");
            
            //2. Ctrl + A (Select All): act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
            act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
            //3. Ctrl + C (Copy): act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
            act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
            //4. Tab (Move focus to second textarea): act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
            act.keyDown(Keys.TAB).perform();
            //5. Ctrl + V (Paste): act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
            act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
            
            WebElement box2=driver.findElement(By.id("inputText2"));
            //String pastedText=box2.getDomProperty("value");
            String pastedText=box2.getDomProperty("value");
            System.out.println("[KEYBOARD] Pasted Text in Box 2: "+pastedText);
            //Using compare button also
            WebElement compareButton=driver.findElement(By.className("primaryButtonText"));
            compareButton.click();
            //if texts are identical
            WebElement compared=driver.findElement(By.className("messageForUser"));
            //if(compared.isDisplayed()) {
            	System.out.println(compared.getText());
            //}

        } finally {
        	Thread.sleep(4000);
            driver.quit();
        }
    }
}