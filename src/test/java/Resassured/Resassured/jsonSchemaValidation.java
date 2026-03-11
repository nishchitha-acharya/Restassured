package Resassured.Resassured;
import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class jsonSchemaValidation{
	
	@Test
	public void jsonSchemaValidationTest()
	{
		given()
        
    .when()
        .get("https://reqres.in/api/users?page=2")
        .then()
        .statusCode(200)
        .body(matchesJsonSchemaInClasspath("Resources\\test.json"));
       
	}

}
