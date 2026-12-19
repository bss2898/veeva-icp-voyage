package testng.session4;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class DataProviderIndices {

    @DataProvider(name="loginData",indices={0,2})
    public Object[][] loginData() {

        return new Object[][] {
                {"Admin","admin123"},
                {"User1","pass123"},
                {"User2","pass456"},
                {"User3","pass789"},
                {"User4","pass000"}
        };
    }

    @Test(dataProvider="loginData")
    public void testLogin(String username,String password) {

        System.out.println("Username: "+username);
        System.out.println("Password: "+password);
    }
}