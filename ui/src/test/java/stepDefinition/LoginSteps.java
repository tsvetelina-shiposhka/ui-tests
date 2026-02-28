package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class LoginSteps {

    private final PlaywrightPageProvider pageProvider;
    private final LoginPage loginPage;
    private final HomePage homePage;

    @Given("the user navigates to the Login page")
    public void theUserNavigatesToTheLoginPage() {
        pageProvider.getPage().navigate(loginPage.baseUrl);
    }

    @When("the user enters valid username")
    public void theUserEntersValidUsername() {
        pageProvider.getPage().getByTestId(loginPage.usernameField).fill(loginPage.username);
    }

    @And("the user enters valid password")
    public void theUserEntersValidPassword() {
        pageProvider.getPage().getByTestId(loginPage.passwordField).fill(loginPage.password);

    }

    @And("the user clicks on the login button")
    public void theUserClicksOnTheLoginButton() {
        pageProvider.getPage().getByTestId(loginPage.loginButton).click();

    }


    @Then("the user should see page header value is {string}")
    public void theUserShouldSeeHeaderValueIs(String headerValue) {
        assertThat(pageProvider.getPage().getByTestId(homePage.header)).containsText(headerValue);
    }
}
