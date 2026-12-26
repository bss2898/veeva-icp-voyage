package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    public HomePage(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    WebElement signup_login_button;

    @FindBy(xpath ="//a[contains(normalize-space(.), 'Products')][1]" )
    WebElement products_button;

    public void go_to_login(){
        wait.until(ExpectedConditions.elementToBeClickable(signup_login_button)).click();
    }
    public void go_to_products(){
        wait.until(ExpectedConditions.elementToBeClickable(products_button)).click();
    }
}
