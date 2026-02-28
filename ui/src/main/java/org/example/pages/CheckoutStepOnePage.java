package org.example.pages;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CheckoutStepOnePage {

    @Value("${ui.firstName}")
    public String firstName;

    @Value("${ui.lastName}")
    public String lastName;

    @Value("${ui.postalCode}")
    public String postalCode;

    public final String firstNameField = "firstName";
    public final String lastNameField = "lastName";
    public final String postalCodeField = "postalCode";
    public final String continueButton = "continue";
}
