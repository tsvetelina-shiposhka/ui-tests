package org.example.pages;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CheckoutCompletePage  {

    @Value("${ui.checkoutComplete.url}")
    public String checkoutCompleteUrl;

    public final String completeHeader = "complete-header";
}