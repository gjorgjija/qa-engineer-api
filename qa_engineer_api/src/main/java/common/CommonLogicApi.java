package common;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class CommonLogicApi {
    public static RequestSpecification getRequestSpecification(){
        return given().
                contentType(ContentType.JSON).
                accept(ContentType.JSON).
                header("Content-Type", "application/json").
                header("x-api-key", "reqres-free-v1");
    }

    public static String getPositivePathPayload(String username, String email, String password){
        return "{\n" +
                "  \"username\": \"" + username + "\",\n" +
                "  \"email\": \"" + email + "\",\n" +
                "  \"password\": \"" + password + "\"\n" +
                "}";
    }

    public static String getNegativePathPayload(String email){
        return "{\n" +
                "  \"email\": \"" + email + "\",\n" +
                "}";
    }
}
