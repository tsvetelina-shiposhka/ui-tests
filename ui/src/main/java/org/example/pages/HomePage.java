package org.example.pages;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HomePage {
    @Value("${ui.homepage.url}")
    public String homepageUrl;

    public final String header = "title";

}
