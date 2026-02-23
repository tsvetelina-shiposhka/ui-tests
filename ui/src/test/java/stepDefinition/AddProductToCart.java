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


import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class AddProductToCart {


    private final PlaywrightPageProvider pageProvider;
    private final HomePage homePage;

    @Given("user is logged in")
    public void userIsLoggedIn() {
        Page page = pageProvider.getPage();

        page.navigate("https://www.saucedemo.com/");

        page.fill("[data-test='username']", "standard_user");
        page.fill("[data-test='password']", "secret_sauce");
        page.click("[data-test='login-button']");

        assertThat(page).hasURL("https://www.saucedemo.com/inventory.html");

    }

    @When("user navigates to the Home page")
    public void userNavigatesToTheHomePage() {
        pageProvider.getPage().navigate("https://www.saucedemo.com/inventory.html");
        System.out.println("Navigating to Home page");

    }


    @And("user clicks the Add to cart button for the Sauce Labs Fleece Jacket product")
    public void userClicksAddToCart() {
        pageProvider.getPage()
                .locator("[data-test='add-to-cart-sauce-labs-fleece-jacket']")
                .click();
    }

    @Then("user should see a red notification number on the cart icon")
    public void userShouldSeeNotification() {
        assertThat(pageProvider.getPage()
                .locator(".shopping_cart_badge"))
                .isVisible();

    }


}