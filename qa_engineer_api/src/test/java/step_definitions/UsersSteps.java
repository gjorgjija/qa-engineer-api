package step_definitions;

import org.json.JSONArray;
import org.json.JSONObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.util.*;

import static common.CommonLogicApi.getRequestSpecification;
import static io.restassured.RestAssured.baseURI;
import static step_definitions.BaseSteps.setResponse;
import static utilities.Helpers.assertUserObjectKeys;

public class UsersSteps {
    public static Response response;

    @Given("I send get request to {string}")
    public void i_send_get_request_to(String endpoint){
        baseURI = "https://reqres.in/api";
        RequestSpecification request = getRequestSpecification();
        response = request.get(endpoint);
        setResponse(response);
    }


    @Then("I validate response contains list of users")
    public void i_validate_response_contains_list_of_users(){
        int perPage = response.jsonPath().getInt("per_page");
        JSONArray data = new JSONArray(response.jsonPath().getList("data"));
        System.out.println("First page of users contains: " + data.length() + " users");
        Assert.assertEquals(data.length(), perPage);
        JSONObject userObject = data.getJSONObject(0);
        List<String> keys = new ArrayList<>();
        for (String key: userObject.keySet()) {
            keys.add(key);
            System.out.println("User object contains key: '" + key + "'");
        }
        assertUserObjectKeys(keys);
    }
}
