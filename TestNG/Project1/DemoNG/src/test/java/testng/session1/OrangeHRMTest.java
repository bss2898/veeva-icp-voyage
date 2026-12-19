
package testng.session1;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class OrangeHRMTest {

    WebDriver driver;

    //1. Open OrangeHRM application
    //Reference: @Test(priority=1)
    @Test(priority =1)
    public void openApp() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    //2. Verify company logo
    //Reference: @Test(priority=2)
    @Test(priority=2)
    public void testLogo() {
        boolean status=driver.findElement(By.cssSelector("img[alt='company-branding']")).isDisplayed();
        System.out.println("Logo Displayed: "+status);
    }

    //3. Login to OrangeHRM
    //Reference: @Test(priority=3)
    @Test(priority=3)
    public void testLogin() {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        System.out.println("Login Successful");
    }

    //4. Close browser
    //Reference: @Test(priority=4)
    @Test(priority=4)
    public void closeApp() {
        driver.close();
    }
}
