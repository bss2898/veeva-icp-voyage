package testng.session2;

import org.testng.annotations.Test;
import org.testng.Assert;

public class AssertionsDemo {

    @Test
    public void ifElseDemo() {

        int actual=10;
        int expected=10;

        if(actual==expected) {
            System.out.println("Test Passed");
        }
        else {
            System.out.println("Test Failed");
        }
    }

    @Test
    public void assertEqualsDemo() {
        Assert.assertEquals(10,10);
        System.out.println("Equals Passed");
    }

    @Test
    public void assertNotEqualsDemo() {
        Assert.assertNotEquals(10,20);
        System.out.println("Not Equals Passed");
    }

    @Test
    public void assertTrueDemo() {
        Assert.assertTrue(10>5);
        System.out.println("True Passed");
    }

    @Test
    public void assertFalseDemo() {
        Assert.assertFalse(10<5);
        System.out.println("False Passed");
    }

    @Test
    public void assertFailDemo() {
        Assert.fail("Intentional Failure");
    }
}