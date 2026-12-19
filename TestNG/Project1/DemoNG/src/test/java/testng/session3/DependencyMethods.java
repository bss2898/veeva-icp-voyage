package testng.session3;

import org.testng.annotations.Test;
import org.testng.Assert;

public class DependencyMethods {

    @Test(priority=1)
    public void openApp() {
        System.out.println("Opening Application");
        Assert.assertTrue(true);
    }

    @Test(priority=2,dependsOnMethods={"openApp"})
    public void login() {
        System.out.println("Login");
        Assert.assertTrue(false);
    }

    @Test(priority=3,dependsOnMethods={"login"})
    public void search() {
        System.out.println("Search");
        Assert.assertTrue(true);
    }

    @Test(priority=4,dependsOnMethods={"login","search"})
    public void advSearch() {
        System.out.println("Advanced Search");
        Assert.assertTrue(true);
    }

    @Test(priority=5,dependsOnMethods={"advSearch"})
    public void logout() {
        System.out.println("Logout");
        Assert.assertTrue(true);
    }
}