package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.function.LongFunction;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver drive,WebDriverWait wait){
        this.driver=drive;
        this.wait=wait;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//input[@type='email' and @data-qa='signup-email']")
    WebElement sign_up_email;
    @FindBy(xpath = "//input[@type='text' and @data-qa='signup-name']")
    WebElement getSign_up_name;
    @FindBy(xpath = "//button[@type='submit' and @data-qa='signup-button']")
    WebElement Sign_up_submit;

    @FindBy(xpath = "//input[@type='email'][@data-qa='login-email']")
    WebElement login_email;
    @FindBy(xpath = "//input[@data-qa='login-password']")
    WebElement login_password;
    @FindBy(xpath = "//button[@data-qa='login-button']")
    WebElement login_submit;

    //NO signup methods being created for now only login
    public void enter_login_details(String email,String pwd){
        wait.until(ExpectedConditions.visibilityOf(login_email)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOf(login_password)).sendKeys(pwd);
    }
    public void click_login(){
        wait.until(ExpectedConditions.elementToBeClickable(login_submit)).click();
    }


}
