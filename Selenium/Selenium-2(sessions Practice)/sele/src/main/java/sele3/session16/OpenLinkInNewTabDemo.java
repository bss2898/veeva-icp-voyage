package sele3.session16;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkInNewTabDemo {

    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://the-internet.herokuapp.com/");
            Actions act=new Actions(driver);

            //1. Locate 'Checkboxes' link: By.linkText("Checkboxes")
            WebElement checkboxesLink=driver.findElement(By.linkText("Checkboxes"));

            //2. Open link in a new tab using Ctrl + Click: act.keyDown(Keys.CONTROL).click(checkboxesLink).keyUp(Keys.CONTROL).perform();
            act.keyDown(Keys.CONTROL).click(checkboxesLink).keyUp(Keys.CONTROL).perform();
            
            //3. Capture window handles into a List: List<String> windowIds=new ArrayList<>(driver.getWindowHandles());
            List<String> windowIds=new ArrayList<>(driver.getWindowHandles());

            //4. Switch to Child Tab (index 1) and verify URL: driver.switchTo().window(windowIds.get(1));
            driver.switchTo().window(windowIds.get(1));
            System.out.println("[CHILD TAB] URL: "+driver.getCurrentUrl());

            //5. Switch back to Parent Tab (index 0) and verify URL: driver.switchTo().window(windowIds.get(0));
            driver.switchTo().window(windowIds.get(0));
            System.out.println("[PARENT TAB] URL: "+driver.getCurrentUrl());

        } finally {
            driver.quit();
        }
    }
}