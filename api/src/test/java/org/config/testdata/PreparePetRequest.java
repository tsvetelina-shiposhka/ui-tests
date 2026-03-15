package org.config.testdata;

import com.github.javafaker.Faker;
import context.ContextKeys;
import context.ScenarioContext;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.config.models.Category;
import org.config.models.PetRequest;
import org.config.models.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PreparePetRequest {

    @Value("${api.pet.base.url}")
    String baseApiUrl;

    @Value("${api.createPet.path}")
    String createPetUrl;

    @Getter
    private final ScenarioContext scenarioContext;

    public RequestSpecification getCreatedPetRequestSpecification() {
        PetRequest petRequest = prepareRequest();
        scenarioContext.set(ContextKeys.PET_REQUEST, petRequest);

        return RestAssured.given()
                .baseUri(baseApiUrl)
                .contentType(ContentType.JSON)
                .body(petRequest);
    }

    private PetRequest prepareRequest() {
        Faker faker = new Faker();
        return PetRequest.builder()
                .id(faker.number().randomDigit())
                .name(faker.name().firstName())
                .category(
                        Category.builder()
                                .id(faker.number().randomDigit())
                                .name(faker.name().firstName())
                                .build()
                )
                .photoUrls(List.of("string"))
                .tags(
                        List.of(Tag.builder()
                                .id(faker.number().randomDigit())
                                .name(faker.name().firstName())
                                .build()
                        ))
                .status("available")
                .build();

    }

}