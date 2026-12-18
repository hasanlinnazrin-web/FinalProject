
package Tests;

import Base.BaseTest;
import Pages.SearchProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class SearchProductPageTest extends BaseTest {

    private static final String KEYWORD = "dress";

    @Test(groups = {"ui", "smoke"})
    public void searchDressProductTest() {

        SearchProductPage searchPage = new SearchProductPage(driver);

        // Sayta daxil ol və məhsul axtar
        searchPage.openAndSearch(KEYWORD);

        // Məhsul adlarını əldə et
        List<String> results = searchPage.getProductNames();

        // Assert 1: Nəticələr boş olmamalıdır
        Assert.assertFalse(
                results.isEmpty(),
                "Dress üçün heç bir məhsul tapılmadı!"
        );

        // Assert 2: Hər məhsulun adında dress olmalıdır
        for (String name : results) {

            Assert.assertTrue(
                    name.toLowerCase().contains(KEYWORD),
                    "Yanlış nəticə tapıldı: " + name
            );
        }
    }
}
