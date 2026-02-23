package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.CheckoutStepTwoPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class CheckoutStepTwo {

    private final PlaywrightPageProvider pageProvider;
    private final CheckoutStepTwoPage checkoutStepTwoPage;

    @When("user sees chosen product in Checkout second step")
    public void userSeesChosenProduct() {
        assertThat(pageProvider.getPage())
                .hasURL(checkoutStepTwoPage.checkoutStepTwoUrl);
        assertThat(pageProvider.getPage()
                .getByTestId(checkoutStepTwoPage.inventoryItemName))
                .isVisible();
    }

    @When("user clicks on the finish button")
    public void userClicksOnFinishButton() {
        pageProvider.getPage()
                .getByTestId(checkoutStepTwoPage.finishButton)
                .click();
    }

    @Then("user should see thank you page")
    public void userShouldSeeThankYouPage() {
        assertThat(pageProvider.getPage()
                .getByTestId(checkoutStepTwoPage.completeHeader))
                .containsText("Thank you for your order!");
    }
}