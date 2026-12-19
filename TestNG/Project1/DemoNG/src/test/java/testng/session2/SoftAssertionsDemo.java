package testng.session2;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionsDemo {

    @Test
    public void softAssertDemo() {

        SoftAssert sa=new SoftAssert();

        System.out.println("Statement 1");

        sa.assertEquals(10,20);

        System.out.println("Statement 2");

        sa.assertTrue(false);

        System.out.println("Statement 3");
        sa.assertAll();
    }
}