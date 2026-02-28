package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.CheckoutStepOnePage;
import org.example.pages.CheckoutStepTwoPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class CheckoutStepOne {

    private final PlaywrightPageProvider pageProvider;
    private final CheckoutStepOnePage checkoutStepOnePage;
    private final CheckoutStepTwoPage checkoutStepTwoPage;


    @When("the user enters valid first name")
    public void theUserEntersValidFirstName() {
        pageProvider.getPage().getByTestId(checkoutStepOnePage.firstNameField)
                .fill(checkoutStepOnePage.firstName);
    }

    @And("the user enters valid last name")
    public void theUserEntersValidLastName() {
        pageProvider.getPage().getByTestId(checkoutStepOnePage.lastNameField)
                .fill(checkoutStepOnePage.lastName);
    }

    @And("the user enters valid postal code")
    public void theUserEntersValidZipPostalCode() {
        pageProvider.getPage().getByTestId(checkoutStepOnePage.postalCodeField)
                .fill(checkoutStepOnePage.postalCode);
    }

    @And("the user clicks on the continue button")
    public void theUserClicksOnTheContinueButton() {
        pageProvider.getPage().getByTestId(checkoutStepOnePage.continueButton).click();
    }

    @Then("the user should see checkout page header {string}")
    public void theUserShouldSeeHeaderValueIs(String headerValue) {
        pageProvider.getPage().navigate(checkoutStepTwoPage.checkoutStepTwoUrl);
        assertThat(pageProvider.getPage().
                getByTestId(checkoutStepTwoPage.checkoutStepTwoTitle))
                .containsText(headerValue);

    }
}