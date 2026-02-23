package Drivers;

import com.microsoft.playwright.*;
import io.cucumber.spring.ScenarioScope;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@ScenarioScope
public class PlaywrightPageProvider {

    @Value("${ui.headless}")
    private boolean isHeadless;

    private Page page;

    public Page getPage() {
        if (page == null) {
            initBrowser();
        }
        return page;
    }

    private void initBrowser() {
        Playwright playwright = Playwright.create();
        playwright.selectors().setTestIdAttribute("data-test");

        Browser browser = launchBrowser(playwright);
        page = browser.newPage();
    }

    private Browser launchBrowser(Playwright playwright) {
        return playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(isHeadless)
                .setTimeout(30000));
    }
}
