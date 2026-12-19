package testng.session3;

import org.testng.annotations.Test;

public class LoginTest {

    @Test(groups={"sanity"})
    public void loginByEmail() {
        System.out.println("Login By Email");
    }

    @Test(groups={"regression"})
    public void loginByFacebook() {
        System.out.println("Login By Facebook");
    }

    @Test(groups={"sanity","regression"})
    public void loginByTwitter() {
        System.out.println("Login By Twitter");
    }
}