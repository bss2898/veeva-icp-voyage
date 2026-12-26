package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Logged_in_Page {
    WebDriver driver;
    WebDriverWait wait;

    public Logged_in_Page(WebDriver drive, WebDriverWait wait){
        this.driver=drive;
        this.wait=wait;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//a[contains(text(),' Logged in as ')]")
    WebElement loggedin_confirm;
    //(xpath="//a[contains(.,'Logged in as')]")

    public String return_logged_in_user(){
        return wait.until(ExpectedConditions.visibilityOf(loggedin_confirm)).getText();
    }

}
