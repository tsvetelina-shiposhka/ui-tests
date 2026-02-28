package org.example.pages;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CheckoutStepTwoPage {

    @Value("${ui.checkoutStepTwo.url}")
    public String checkoutStepTwoUrl;

    public final String checkoutStepTwoTitle ="title";
    public final String inventoryItemName = "inventory-item-name";
    public final String finishButton = "finish";
    public final String completeHeader = "complete-header";
}