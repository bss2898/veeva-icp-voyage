
package testng.session1;

import org.testng.annotations.Test;

public class PriorityDemo {
    @Test(priority = 3)
    public void logout() {
        System.out.println("Logout");
    }

    @Test(priority = 1)
    public void openApp() {
        System.out.println("Open Application");
    }

    @Test(priority = 2)
    public void login() {
        System.out.println("Login");
    }
}
