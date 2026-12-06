package sele3.session18;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotDemo {

    //Reusable user-defined method (accepts TakesScreenshot: works for casted WebDriver OR any WebElement)
    public static void captureScreenshot(TakesScreenshot source,String fileName) {
        //1. Build dynamic folder path using System.getProperty("user.dir"): String folderPath=System.getProperty("user.dir")+"\\screenshots";
        String folderPath=System.getProperty("user.dir")+"\\screenshots";
        
        File dir=new File(folderPath);
        if(!dir.exists()) {
            dir.mkdirs();
        }

        //2. Capture screenshot as OutputType.FILE: File srcFile=source.getScreenshotAs(OutputType.FILE);
        File srcFile=source.getScreenshotAs(OutputType.FILE);

        //3. Create target File and move using renameTo(): File targetFile=new File(folderPath+"\\"+fileName+".png");
        File targetFile=new File(folderPath+"\\shot3"+".png");
        //boolean saved=srcFile.renameTo(targetFile);
        boolean saved=srcFile.renameTo(targetFile);
        System.out.println("[SCREENSHOT] Saved "+fileName+".png: "+saved);
    }

    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://testautomationpractice.blogspot.com/");

            //4. Full Page Screenshot - cast driver to TakesScreenshot and call helper:
            //TakesScreenshot ts=(TakesScreenshot)driver;
            TakesScreenshot ts=(TakesScreenshot)driver;
            //captureScreenshot(ts,"fullpage");

            //5. Specific Area Screenshot - locate the BookTable section: //table[@name='BookTable']
            WebElement tableSection=driver.findElement(By.xpath("//table[@name='BookTable']"));
            //captureScreenshot(tableSection,"table_section");

            //6. Specific WebElement Screenshot - locate page heading: //h1[@class='title']
            WebElement headingEl=driver.findElement(By.xpath("//h1[@class='title']"));
            captureScreenshot(headingEl,"heading_element");

        } finally {
            driver.quit();
        }
    }
}