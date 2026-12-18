
package Tests;

import Base.BaseTest;
import Pages.SubscriptionPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SubscriptionPageTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifySubscription() {

        // 1. Page object yaradılır
        SubscriptionPage subscriptionPage =
                new SubscriptionPage(driver);

        // 2. Website açılır
        subscriptionPage.open();

        // 3. Səhifənin aşağısına scroll edilir
        subscriptionPage.scrollToBottom();

        // 4. Email daxil edilir
        subscriptionPage.enterEmail("nazrin.aliyeva1598@gmail.com");

        // 5. Subscribe düyməsinə klik edilir
        subscriptionPage.clickSubscribe();

        // 6. Success message yoxlanılır
        Assert.assertTrue(
                subscriptionPage.isSuccessMessageDisplayed(),
                "Subscription success message is not displayed!"
        );

        // 7. Mesajın mətni yoxlanılır
        Assert.assertEquals(
                subscriptionPage.getSuccessMessage(),
                "You have been successfully subscribed!",
                "Subscription message is incorrect!"
        );
    }
}
