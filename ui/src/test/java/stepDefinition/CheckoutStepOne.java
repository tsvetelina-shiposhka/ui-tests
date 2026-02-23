package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.CheckoutStepOnePage;
import org.springframework.beans.factory.annotation.Value;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class CheckoutStepOne {

    private final PlaywrightPageProvider pageProvider;
    private final CheckoutStepOnePage checkoutStepOnePage;

    @Value("${ui.firstName}")
    private String firstName;

    @Value("${ui.lastName}")
    private String lastName;

    @Value("${ui.postalCode}")
    private String postalCode;

    @When("user enters valid first name")
    public void userEntersValidFirstName() {
        pageProvider.getPage()
                .getByTestId(checkoutStepOnePage.firstNameField)
                .fill(firstName);
    }

    @And("user enters valid last name")
    public void userEntersValidLastName() {
        pageProvider.getPage()
                .getByTestId(checkoutStepOnePage.lastNameField)
                .fill(lastName);
    }

    @And("user enters valid postal code")
    public void userEntersValidZipPostalCode() {
        pageProvider.getPage()
                .getByTestId(checkoutStepOnePage.postalCodeField)
                .fill(postalCode);
    }

    @And("user clicks on the continue button")
    public void userClicksOnTheContinueButton() {
        pageProvider.getPage()
                .getByTestId(checkoutStepOnePage.continueButton)
                .click();
    }

    @Then("user should see checkout page header Checkout: Overview")
    public void userShouldSeeHeaderValueIs() {
        assertThat(pageProvider.getPage()
                .locator("[data-test='title']"))
                .containsText("Checkout: Overview");
    }
}