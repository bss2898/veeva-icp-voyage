package testng.session2;

import org.testng.annotations.Test;
import org.testng.Assert;

public class HardAssertionsDemo {

    @Test
    public void hardAssertDemo() {

        System.out.println("Statement 1");

        Assert.assertEquals(10,20);

        System.out.println("Statement 2");
        System.out.println("Statement 3");
    }
}