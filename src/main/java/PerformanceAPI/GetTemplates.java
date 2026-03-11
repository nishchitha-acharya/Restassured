package PerformanceAPI;

import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetTemplates {

	@Test(priority = 1)
	public void getSingleTemplate()

	{
		HashMap data = new HashMap();
		data.put("user[user_name]", "adminperformance@teamyogi.com");
		data.put("user[password]", "Welcome@123");

		Response loginResponse = RestAssured.given().contentType(ContentType.JSON).body(data)
				.post("https://eauth.engagedly.com/login");
		String cookieValue = loginResponse.getCookie("advaya");
		// System.out.println(cookieValue);

		given()
		        .header("Cookie", "advaya=" + cookieValue)
		.when()
				.get("https://durjaya.engagedly.com/v1/library/templates/685cdbda63825ee0c6290165?_=1753790610249")
		.then()
		        
		        .body("data.id", equalTo("685cdbda63825ee0c6290165"))
		        .statusCode(201)
		        .log().all();
	}

}