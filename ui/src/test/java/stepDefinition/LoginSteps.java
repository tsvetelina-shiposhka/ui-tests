package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.springframework.beans.factory.annotation.Value;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class LoginSteps {

    @Value("${ui.base.url}")
    private String baseUrl;

    @Value("${ui.username}")
    private String username;

    @Value("${ui.password}")
    private String password;

    private final PlaywrightPageProvider pageProvider;
    private final LoginPage loginPage;
    private final HomePage homePage;

    @Given("user navigates to the Login page")
    public void userNavigatesToTheLoginPage() {
        pageProvider.getPage().navigate(baseUrl);
        System.out.println("Step 0: user navigates to the Login page");
    }

    @When("user enters valid username")
    public void userEntersValidUsername() {
        pageProvider.getPage().locator(loginPage.UsernameField).fill(username);
        System.out.println("Step 2: user enters valid username");
    }

    @And("user enters valid password")
    public void userEntersValidPassword() {
        pageProvider.getPage().getByTestId(loginPage.PasswordField).fill(password);
        System.out.println("Step 3: user enters valid password");
    }
@And("user clicks on the login button")
    public void userClicksOnTheLoginButton() {
        pageProvider.getPage().getByTestId(loginPage.LoginButton).click();
        System.out.println("Step 4: user clicks on the login button");
    }


    @Then("user should see page header value is {string}")
    public void userShouldSeeHeaderValueIs(String headerValue) {
        assertThat(pageProvider.getPage().getByTestId(homePage.Header)).containsText(headerValue);
    }
}
