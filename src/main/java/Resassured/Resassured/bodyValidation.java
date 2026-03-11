package Resassured.Resassured;
import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class bodyValidation {
	
	@Test(priority=1)
	public void usingBodyMethod()
	{
		given() .header("x-api-key", "reqres-free-v1")
		
		 .when() .get("https://reqres.in/api/users?page=2") .then() .statusCode(200)
		 .body("data[4].first_name", equalTo("George")) .log().all();
	}
	@Test(priority=2)
	public void usingAssertion()
	{
		
		Response res = given().header("x-api-key", "reqres-free-v1").when().get("https://reqres.in/api/users?page=2");
		Assert.assertEquals(res.getStatusCode(), 200);
		String FirstName = res.jsonPath().get("data[4].first_name").toString();
		Assert.assertEquals(FirstName, "George");
	}
	@Test(priority=3)
	public void bodyValidate() {
		
		Response res = given().header("x-api-key", "reqres-free-v1").when().get("https://reqres.in/api/users?page=2");
		// JSONObject jo = new JSONObject(res.toString());
		JSONObject jo = new JSONObject(res.getBody().asString());
		boolean status = false;

		for (int i = 0; i < jo.getJSONArray("data").length(); i++) {
			String first_name = jo.getJSONArray("data").getJSONObject(i).get("first_name").toString();
			// System.out.println(first_name);
			if (first_name.equals("George")) {
				status = true;
				break;// System.out.println("user name is present");
			}
	}
		Assert.assertEquals(status, true);
		
	}
	
}
