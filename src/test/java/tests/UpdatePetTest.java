package tests;

import constants.Endpoints;
import constants.JsonPaths;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Category;
import models.Pet;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.RandomUtils;

import java.net.HttpURLConnection;

import static io.restassured.RestAssured.given;

public class UpdatePetTest extends BaseTest {

    @Test(description = "Test Case 3 - Update a Pet")
    public void updatePet() {
        Response createResponse = createPet(pet);
        createdPetIds.add(createResponse.jsonPath().getLong(JsonPaths.ID));
        Assert.assertEquals(createResponse.getStatusCode(), HttpURLConnection.HTTP_OK, "Status code of create is not 200");
        Pet createdPet = createResponse.as(Pet.class);

        String newCategoryName = RandomUtils.getRandomAlphabeticString();
        createdPet.setCategory(new Category(RandomUtils.getRandomLong(1, 1000), newCategoryName));

        Response updateResponse = given().spec(getBaseReqSpec()).contentType(ContentType.JSON)
                .body(createdPet).when().put(Endpoints.PET);
        Assert.assertEquals(updateResponse.getStatusCode(), HttpURLConnection.HTTP_OK, "Status code of update is not 200");
        Assert.assertEquals(updateResponse.as(Pet.class).getCategory().getName(), newCategoryName, "Category name in the update response is not the new one");

        Response getResponse = getPet(createdPet.getId());
        Assert.assertEquals(getResponse.getStatusCode(), HttpURLConnection.HTTP_OK, "Status code of get is not 200");
        Assert.assertEquals(getResponse.as(Pet.class).getCategory().getName(), newCategoryName, "Category name was not changed");
    }
}
