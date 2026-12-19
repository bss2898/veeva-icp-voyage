package testng.session2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class AnnotationsDemo1 {

    @BeforeMethod
    public void login() {
        System.out.println("Login");
    }

    @Test
    public void search() {
        System.out.println("Search");
    }

    @Test
    public void advancedSearch() {
        System.out.println("Advanced Search");
    }

    @AfterMethod
    public void logout() {
        System.out.println("Logout");
    }
}