package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.CartPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class NavigateToCart {

    private final PlaywrightPageProvider pageProvider;
    private final CartPage cartPage;

    @And("user added a product to the shopping cart")
    public void userAddedAProductToTheShoppingCart() {
        pageProvider.getPage()
                .locator(cartPage.addToCartButton)
                .click();
    }

    @When("user navigates to shopping cart page")
    public void userNavigatesToShoppingCartPage() {
        pageProvider.getPage()
                .locator(cartPage.cartIcon)
                .click();
    }

    @And("user sees selected product")
    public void userSeesSelectedProduct() {
        assertThat(pageProvider.getPage()
                .locator(cartPage.cartList))
                .isVisible();
    }

    @And("user clicks the Checkout button")
    public void userClicksTheCheckoutButton() {
        pageProvider.getPage()
                .locator(cartPage.checkoutButton)
                .click();
    }

    @Then("user should redirect to checkout step one page")
    public void userShouldRedirectToCheckoutStepOnePage() {
        assertThat(pageProvider.getPage()
                .locator(cartPage.checkoutHeader))
                .containsText("Checkout: Your Information");
    }
}