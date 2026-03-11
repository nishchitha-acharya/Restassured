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

public class CreateTemplate {
	
	
	@Test
	public void createTemplate()
	{
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("user[user_name]", "adminperformance@teamyogi.com");
		data.put("user[password]", "Welcome@123");

		Response loginResponse = RestAssured.given().contentType(ContentType.JSON).body(data)
				.post("https://eauth.engagedly.com/login");
		String cookieValue = loginResponse.getCookie("advaya");
		// System.out.println(cookieValue);
		
		HashMap<String, String> map1 = new HashMap<String, String>();
		map1.put("content_type", "Performance");
		map1.put("content_data[title]", "Review Template nishchitha");
		map1.put("owner_id", "4d1e01a6-306f-4577-b523-91a68e6830db");
		map1.put("organisation_id", "9db14c31-5c6d-47c5-850f-54d994df8d93");
		map1.put("content_data[archived]", "false");
		//map1.put("content_data[code]", "6d36572a-cacf-4963-af96-4ec3d56a02fd");
		map1.put("scope", "user");

		given()
		        .header("Cookie", "advaya=" + cookieValue)
		        .body(map1)
		        
		        .when()
		        .post("https://durjaya.engagedly.com/v1/library/templates")
		        .then()
		        .log().all();
	}
	
	

}

