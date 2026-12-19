package testng.session3;

import org.testng.annotations.Test;

public class PaymentTest {

    @Test(groups={"sanity","functional"})
    public void paymentInRupees() {
        System.out.println("Payment In Rupees");
    }

    @Test(groups={"regression","functional"})
    public void paymentInDollars() {
        System.out.println("Payment In Dollars");
    }
}