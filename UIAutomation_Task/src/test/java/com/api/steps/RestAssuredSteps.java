package com.api.steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.junit.Assert.*;

public class RestAssuredSteps {
    Response res;

    @Given("I perform a GET request to {string}")
    public void get_request(String url){
        res = given().when().get(url).then().statusCode(200).extract().response();
    }

    @Then("the response should contain {string}")
    public void contains_field(String key){
        assertTrue(res.asString().contains(key));
    }

    @Given("I perform a POST request to {string} with the sample order payload")
    public void post_request(String url){
        String body = "{\"order_id\":\"12345\",\"customer\":{\"name\":\"Jane Smith\"},\"payment\":{\"transaction_id\":\"txn_67890\"},\"items\":[{\"product_id\":\"A101\",\"name\":\"Wireless Headphones\"}]}";
        res = given().header("Content-Type","application/json").body(body).when().post(url).then().statusCode(200).extract().response();
    }

    @Then("the response should echo the customer's name as {string}")
    public void verify_name(String name){ assertTrue(res.asString().contains(name)); }

    @Then("the response should echo payment transaction id as {string}")
    public void verify_txn(String txn){ assertTrue(res.asString().contains(txn)); }

    @Then("the response should echo product id {string} and name {string}")
    public void verify_product(String id, String nm){
        assertTrue(res.asString().contains(id));
        assertTrue(res.asString().contains(nm));
    }
}
