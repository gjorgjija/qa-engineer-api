package step_definitions;

import io.restassured.response.Response;

public class BaseSteps {
    protected static Response response;

    public static Response getResponse() {
        return response;
    }

    public static void setResponse(Response resp) {
        response = resp;
    }
}
