package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.CheckoutCompletePage;
import org.example.pages.CheckoutStepTwoPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class CheckoutStepTwo {

    private final PlaywrightPageProvider pageProvider;
    private final CheckoutStepTwoPage checkoutStepTwoPage;
    private final CheckoutCompletePage checkoutCompletePage;

    @When("the user sees chosen product in Checkout second step")
    public void theUserSeesChosenProduct() {
        assertThat(pageProvider.getPage())
                .hasURL(checkoutStepTwoPage.checkoutStepTwoUrl);
        assertThat(pageProvider.getPage()
                .getByTestId(checkoutStepTwoPage.inventoryItemName))
                .isVisible();
    }

    @When("the user clicks on the finish button")
    public void theUserClicksOnFinishButton() {
        pageProvider.getPage()
                .getByTestId(checkoutStepTwoPage.finishButton)
                .click();
    }

    @Then("the user should see {string} page")
    public void theUserShouldSeeThankYouPage(String headerValue) {
        pageProvider.getPage().navigate(checkoutCompletePage.checkoutCompleteUrl);
        assertThat(pageProvider.getPage()
                .getByTestId(checkoutCompletePage.completeHeader))
                .containsText(headerValue);
    }

}
