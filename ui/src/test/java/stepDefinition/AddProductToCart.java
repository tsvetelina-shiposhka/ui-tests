package stepDefinition;

import Drivers.PlaywrightPageProvider;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import lombok.RequiredArgsConstructor;
import org.example.pages.CartPage;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;


import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class AddProductToCart {


    private final PlaywrightPageProvider pageProvider;
    private final LoginPage loginPage;
    private final HomePage homePage;
    private final CartPage cartPage;

    @Given("the user is logged in")
    public void theUserIsLoggedIn() {
        Page page = pageProvider.getPage();

        page.navigate(loginPage.baseUrl);
        page.getByTestId(loginPage.usernameField).fill(loginPage.username);
        page.getByTestId(loginPage.passwordField).fill(loginPage.password);
        page.getByTestId(loginPage.loginButton).click();
        assertThat(page).hasURL(homePage.homepageUrl);

    }

    @When("the user navigates to the Home page")
    public void theUserNavigatesToTheHomePage() {
        pageProvider.getPage().navigate(homePage.homepageUrl);

    }

    @And("the user clicks the Add to cart button for the Sauce Labs Fleece Jacket product")
    public void theUserClicksAddToCart() {
        pageProvider.getPage().getByTestId(cartPage.addToCartButton).click();
    }

    @Then("the user should see a red notification number on the cart icon")
    public void theUserShouldSeeNotification() {
        assertThat(pageProvider.getPage().getByTestId(cartPage.cartIcon))
                .isVisible();

    }
}