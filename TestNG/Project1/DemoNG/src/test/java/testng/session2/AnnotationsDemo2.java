package testng.session2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class AnnotationsDemo2 {

    @BeforeClass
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

    @AfterClass
    public void logout() {
        System.out.println("Logout");
    }
}