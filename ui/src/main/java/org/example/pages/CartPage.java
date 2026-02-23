package org.example.pages;

import org.springframework.stereotype.Component;

@Component
public class CartPage {

    public String addToCartButton = "[data-test='add-to-cart-sauce-labs-fleece-jacket']";
    public String cartIcon = "[data-test='shopping-cart-link']";
    public String cartList = "[data-test='cart-list']";
    public String checkoutButton = "[data-test='checkout']";
    public String checkoutHeader = "[data-test='title']";
}