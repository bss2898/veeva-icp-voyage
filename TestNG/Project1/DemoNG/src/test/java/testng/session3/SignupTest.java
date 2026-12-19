package testng.session3;

import org.testng.annotations.Test;

public class SignupTest {

    @Test(groups={"sanity"})
    public void signupByEmail() {
        System.out.println("Signup By Email");
    }

    @Test(groups={"regression"})
    public void signupByFacebook() {
        System.out.println("Signup By Facebook");
    }

    @Test(groups={"functional"})
    public void signupByTwitter() {
        System.out.println("Signup By Twitter");
    }
}