package tests;

import constants.JsonPaths;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Pet;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.HttpURLConnection;

public class CreatePetTest extends BaseTest {
    private static final String ALLOW_METHODS_HEADER = "Access-Control-Allow-Methods";
    private static final String DELETE_METHOD = "DELETE";

    @Test(description = "Test Case 1 - Create a Pet")
    public void createPet() {
        Response response = createPet(pet);
        Assert.assertEquals(response.getStatusCode(), HttpURLConnection.HTTP_OK, "Status code is not 200");
        Assert.assertTrue(response.getContentType().contains(ContentType.JSON.toString()), "Content type is not JSON");
        Assert.assertTrue(response.getHeader(ALLOW_METHODS_HEADER).contains(DELETE_METHOD), "Allow methods header doesn't contain DELETE");

        createdPetIds.add(response.jsonPath().getLong(JsonPaths.ID));
        Pet createdPet = response.as(Pet.class);

        Assert.assertEquals(createdPet.getName(), pet.getName(), "Created pet name is not correct");
    }
}
