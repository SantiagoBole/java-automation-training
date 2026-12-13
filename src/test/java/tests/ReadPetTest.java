package tests;

import constants.JsonPaths;
import io.restassured.response.Response;
import models.Pet;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.RandomUtils;

import java.net.HttpURLConnection;

public class ReadPetTest extends BaseTest {

    @Test(description = "Test Case 2 - Get a Pet by ID")
    public void getPetById() {
        Response createResponse = createPet(pet);
        Assert.assertEquals(createResponse.getStatusCode(), HttpURLConnection.HTTP_OK, "Status code of create is not 200");
        createdPetIds.add(createResponse.jsonPath().getLong(JsonPaths.ID));
        Pet createdPet = createResponse.as(Pet.class);

        Response getResponse = getPet(createdPet.getId());
        Assert.assertEquals(getResponse.getStatusCode(), HttpURLConnection.HTTP_OK, "Status code of get is not 200");

        Pet foundPet = getResponse.as(Pet.class);
        Assert.assertEquals(foundPet.getName(), pet.getName(), "Pet name is not the same as the created one");
    }

    @Test(description = "Test Case 4 - Get a Pet by an Invalid ID")
    public void getPetByInvalidId() {
        String invalidId = RandomUtils.getRandomAlphabeticString();

        Response response = getPet(invalidId);
        Assert.assertEquals(response.getStatusCode(), HttpURLConnection.HTTP_BAD_REQUEST, "Status code for an invalid id is not 400 (DEFECT-001)");

        // Note: this will fail - the documentation says 400, the real API returns 404 (DEFECT-001).
        // Don't skip it; the failure is the point.
    }
}
