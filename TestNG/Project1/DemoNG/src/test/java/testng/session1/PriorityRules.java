
package testng.session1;

import org.testng.annotations.Test;

public class PriorityRules {

    @Test(priority = -1)
    public void testA() {
        System.out.println("A");
    }

    @Test
    public void testB() {
        System.out.println("B");
    }

    @Test(priority = 2)
    public void testC() {
        System.out.println("C");
    }

    @Test(priority = 2)
    public void testD() {
        System.out.println("D");
    }
    //Not executed
    public void testE() {
        System.out.println("E");
    }
}
