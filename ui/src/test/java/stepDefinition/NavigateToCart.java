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

    @And("the user added a product to the shopping cart")
    public void theUserAddedAProductToTheShoppingCart() {
        pageProvider.getPage().getByTestId(cartPage.addToCartButton).click();
    }

    @When("the user navigates to shopping cart page")
    public void theUserNavigatesToShoppingCartPage() {
        pageProvider.getPage().getByTestId(cartPage.cartIcon).click();
    }

    @And("the user sees selected product")
    public void theUserSeesSelectedProduct() {
        assertThat(pageProvider.getPage().getByTestId(cartPage.cartList)).isVisible();
    }

    @And("the user clicks the Checkout button")
    public void theUserClicksTheCheckoutButton() {
        pageProvider.getPage().getByTestId(cartPage.checkoutButton).click();
    }

    @Then("the user should redirect to checkout step one page")
    public void theUserShouldRedirectToCheckoutStepOnePage() {
        assertThat(pageProvider.getPage().getByTestId(cartPage.checkoutHeader))
                .containsText("Checkout: Your Information");
    }
}