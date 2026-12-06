package sele3.session17;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

            String file1="C:\\Users\\bss\\Desktop\\test1.txt";
            String file2="C:\\Users\\bss\\Desktop\\test2.txt";

            //1. SINGLE FILE UPLOAD: Locate file input (By.id("filesToUpload")) and pass file1 via sendKeys():
            WebElement uploadInput=driver.findElement(By.id("filesToUpload"));
            uploadInput.sendKeys(file1);

            //2. Validate single uploaded file name: //ul[@id='fileList']/li
            String uploadedSingle=driver.findElement(By.xpath("//ul[@id='fileList']/li")).getText();
            if(uploadedSingle.equals("test1.txt")) {
                System.out.println("[SINGLE UPLOAD - PASS] Uploaded: "+uploadedSingle);
            } else {
                System.out.println("[SINGLE UPLOAD - FAIL] Found: "+uploadedSingle);
            }

            //3. MULTIPLE FILE UPLOAD: Pass both paths separated by "\n" in a single sendKeys() call:
            uploadInput.sendKeys(file1+"\n"+file2);

            //4. Validate uploaded file count using findElements() and size(): //ul[@id='fileList']/li
            List<WebElement> uploadedFiles=driver.findElements(By.xpath("//ul[@id='fileList']/li"));
            System.out.println("[MULTIPLE UPLOAD] Total Files Uploaded: "+uploadedFiles.size());

            //5. Validate both file names using getText():
            //if()
            if(uploadedFiles.get(0).getText().equals("test1.txt")&&uploadedFiles.get(1).getText().equals("test2.txt")) {
                System.out.println("[MULTIPLE UPLOAD - PASS] Both file names verified.");
            } else {
                System.out.println("[MULTIPLE UPLOAD - FAIL] File names mismatch.");
            }

        } finally {
        	Thread.sleep(4000);
            driver.quit();
        }
    }
}