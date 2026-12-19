
package testng.session1;

import org.testng.annotations.Test;

public class TestNGFirst{

    @Test
    public void openApp() {
        System.out.println("Opening application");
    }

    @Test
    public void login() {
        System.out.println("Logging in");
    }

    @Test
    public void logout() {
        System.out.println("Logging out");
    }
}
