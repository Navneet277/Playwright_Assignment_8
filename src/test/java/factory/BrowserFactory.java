package factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import utils.EnvManager;

public class BrowserFactory {

    private static Playwright playwright;

    public static Browser launchBrowser(){
        playwright = Playwright.create();

        String browserName = EnvManager.getBrowser();
        boolean headless = EnvManager.isHeadless();

        Browser browser;

        switch(browserName.toLowerCase()){
            case "firefox":
                browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                break;

            case "webkit":
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                break;

            default:
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));

        }
        return browser;

    }

    public static void closePlaywright(){
        if(playwright!=null)  playwright.close();
    }
}
