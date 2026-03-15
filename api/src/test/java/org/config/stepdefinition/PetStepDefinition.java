package org.config.stepdefinition;

import context.ContextKeys;
import context.ScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.config.models.PetRequest;
import org.config.models.PetResponse;
import org.config.testdata.PreparePetRequest;
import org.springframework.beans.factory.annotation.Value;

import static io.restassured.http.ContentType.JSON;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;


@RequiredArgsConstructor
public class PetStepDefinition {

    @Value("${api.pet.base.url}")
    private String baseApiUrl;

    @Value("${api.createPet.path}")
    private String createPetPath;

    @Value("${api.getExistingPet.path}")
    private String getPetPath;

    private final PreparePetRequest preparePetRequest;
    private final ScenarioContext scenarioContext;

    @When("post request is executed via Create Pet endpoint")
    public void PostRequestIsExecutedViaCreatePetEndpoint() {
        PetResponse petResponse = preparePetRequest.getCreatedPetRequestSpecification()
                .when()
                .post(createPetPath)
                .then()
                .log()
                .all()
                .extract()
                .as(PetResponse.class);

        scenarioContext.set(ContextKeys.PET_RESPONSE, petResponse);

        System.out.println("User created successfully");

    }

    @Then("the created pet is valid")
    public void theCreatedPetIsValid() {

        PetRequest petRequest = scenarioContext.get(ContextKeys.PET_REQUEST, PetRequest.class);
        PetResponse petResponse = scenarioContext.get(ContextKeys.PET_RESPONSE, PetResponse.class);

        assertSoftly(softly -> {
            softly.assertThat(petResponse.getId()).isNotNull();
            softly.assertThat(petResponse.getCategory().getId()).isNotNull();
            softly.assertThat(petResponse.getCategory().getName()).isEqualTo(petRequest.getCategory().getName());
            softly.assertThat(petResponse.getName()).isEqualTo(petRequest.getName());
            softly.assertThat(petResponse.getPhotoUrls()).isEqualTo(petRequest.getPhotoUrls());
            softly.assertThat(petResponse.getTags())
                    .usingRecursiveComparison()
                    .ignoringFields("id")
                    .isEqualTo(petRequest.getTags());
            softly.assertThat(petResponse.getStatus()).isEqualTo(petRequest.getStatus());
        });
    }

    @And("user fetches the created pet by id")
    public void userFetchesTheCreatedPetById() {

        PetRequest petRequest = scenarioContext.get(ContextKeys.PET_REQUEST, PetRequest.class);

        PetResponse fetchedResponse = given()
                .baseUri(baseApiUrl)
                .contentType(JSON)
                .pathParam(ContextKeys.PET_ID_PARAM, petRequest.getId())
                .when()
                .get(getPetPath)
                .then()
                .log()
                .all()
                .extract()
                .as(PetResponse.class);

        scenarioContext.set(ContextKeys.FETCHED_PET_RESPONSE, fetchedResponse);
    }

    @And("both pet objects should match")
    public void bothPetObjectsShouldMatch() {

        PetResponse created = scenarioContext.get(ContextKeys.PET_RESPONSE, PetResponse.class);
        PetResponse fetched = scenarioContext.get(ContextKeys.FETCHED_PET_RESPONSE, PetResponse.class);

        System.out.println("COMPARISON");
        System.out.println("CREATED: id=" + created.getId() + ", name=" + created.getName() + ", category=" + created.getCategory().getName() + ", status=" + created.getStatus());
        System.out.println("FETCHED: id=" + fetched.getId() + ", name=" + fetched.getName() + ", category=" + fetched.getCategory().getName() + ", status=" + fetched.getStatus());

        // SoftAssert
        assertSoftly(softly -> {
            softly.assertThat(created.getName()).isEqualTo(fetched.getName());
            softly.assertThat(created.getCategory().getName()).isEqualTo(fetched.getCategory().getName());
            softly.assertThat(created.getPhotoUrls()).isEqualTo(fetched.getPhotoUrls());
            softly.assertThat(created.getStatus()).isEqualTo(fetched.getStatus());
        });

        // RecursiveComparison
        assertThat(created)
                .usingRecursiveComparison()
                .ignoringFields("id", "category.id", "tags.id")
                .isEqualTo(fetched);
    }
}