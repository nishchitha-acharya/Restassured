package Resassured.Resassured;
import static io.restassured.RestAssured.*;


import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;



import org.testng.annotations.Test;

public class schemaValidator {
	
	@Test
	public void jsonSchemaValidation()
	{
		given()
        
    .when()
        .get("https://jsonplaceholder.typicode.com/posts/1")
        .then()
        .statusCode(200)
        .body(matchesJsonSchemaInClasspath("Resources\\post-schema.json"));
       
	}

}
