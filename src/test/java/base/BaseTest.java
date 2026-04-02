package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import factory.BrowserFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.EnvManager;

public class BaseTest {

    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod
    public void setUp(){
        browser = BrowserFactory.launchBrowser();

        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1280,720));

        page = context.newPage();

        page.setDefaultTimeout(EnvManager.getTimeout());

        page.navigate(EnvManager.getBaseUrl());
    }

    @AfterMethod
    public void tearDown(){
        if(page!=null)  page.close();

        if(context!=null)  context.close();

        if(browser!=null) browser.close();

        BrowserFactory.closePlaywright();
    }
}
