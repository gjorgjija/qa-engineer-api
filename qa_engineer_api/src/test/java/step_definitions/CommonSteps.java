package step_definitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class CommonSteps extends BaseSteps{


    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer int1){
        int responseCode = response.getStatusCode();
        Assert.assertEquals(responseCode, int1);
    }

    @And("the response should contain keys:")
    public void the_response_should_contain_keys(DataTable dataTable){
        List<String> keys = dataTable.asList(String.class);
        for (String key : keys) {
            if (response.jsonPath().get(key) == null) {
                throw new AssertionError("Response does not contain key: " + key);
            }
        }
    }

}
