package tests;

import constants.Endpoints;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.RandomUtils;

import java.net.HttpURLConnection;

import static io.restassured.RestAssured.given;

public class BearerAuthTest {

    @Test(description = "Test Case 5 - Log In with a Bearer Token")
    public void loginWithBearerToken() {
        String token = RandomUtils.getRandomAlphabeticString();

        Response response = given().baseUri(Endpoints.HTTPBIN_URL).auth().oauth2(token).when().get(Endpoints.BEARER);
        Assert.assertEquals(response.getStatusCode(), HttpURLConnection.HTTP_OK, "Status code is not 200");
    }
}
