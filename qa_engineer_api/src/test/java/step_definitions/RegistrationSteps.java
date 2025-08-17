package step_definitions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import static common.CommonLogicApi.*;
import static io.restassured.RestAssured.baseURI;
import static step_definitions.BaseSteps.setResponse;
import static utilities.Helpers.*;

public class RegistrationSteps{
    public static String username = generateUsername();
    public static String email = generateEmail();
    public static String password = generateRandomPassword();
    public Response response;


    @Given("I send post request with valid credentials to {string}")
    public void i_sent_post_request_with_valid_credentials_to(String endpoint){
        baseURI = "https://reqres.in/api/users";
        RequestSpecification request = getRequestSpecification();
        String bodyPayload = getPositivePathPayload(username, email, password);
        request.body(bodyPayload);
        response = request.post(endpoint);
        setResponse(response);
        System.out.println(response.asString());
    }

    @Given("I send post request with only email in the payload to {string}")
    public void i_send_post_request_with_only_email_in_the_payload_to(String endpoint){
        baseURI = "https://reqres.in/api/users";
        RequestSpecification request = getRequestSpecification();
        String bodyPayload = getNegativePathPayload(email);
        request.body(bodyPayload);
        response = request.post(endpoint);
        setResponse(response);
    }

    @And("the response contains appropriate error message")
    public void the_response_contains_appropriate_error_message(){
        String error = response.jsonPath().getString("error");
        String message = response.jsonPath().getString("message");
        Assert.assertEquals(error, "Internal server error");
        Assert.assertEquals(message, "Something went wrong");
    }
}
