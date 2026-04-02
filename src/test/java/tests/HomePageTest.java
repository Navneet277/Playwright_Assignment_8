package tests;

import base.BaseTest;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(HomePageTest.class);

    @Test
    public void testHomePageTitle(){

        String title = page.title();

        log.info("Page Title: {}", title);

        Assert.assertFalse(title.isEmpty());
    }
}
