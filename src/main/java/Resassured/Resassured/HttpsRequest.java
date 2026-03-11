package Resassured.Resassured;

import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class HttpsRequest {
	int id;
	
	 @Test(priority = 1) public void getUser() { given()
	 
	  .when()
	  
	 .get("https://reqres.in/api/users/2").then().statusCode(200).log().all();
	  
	 }
	 

	@Test(priority = 2)
	public void createUser() {

		HashMap map = new HashMap();
		map.put("name", "nishchitha");
		map.put("job", "leader");
		id = given()

				.contentType("application/json").body(map).header("x-api-key", "reqres-free-v1")

				.when()

				.post("https://reqres.in/api/users").jsonPath().getInt("id");
		// .then().log().all();

	}

	@Test(priority = 3, dependsOnMethods = { "createUser" })
	public void updateUser() {

		System.out.println(id);
		HashMap map = new HashMap();
		map.put("name", "nishchitha acharya");
		map.put("job", "leader QA");
		given()

				.contentType("application/json").body(map).header("x-api-key", "reqres-free-v1")

				.when()

				.put("https://reqres.in/api/users/" + id)
				// .jsonPath().getInt("id");
				.then().statusCode(200).log().all();

	}

	@Test(priority = 4, dependsOnMethods = { "createUser" })
	public void deleteUser() {

		given()

				.contentType("application/json").header("x-api-key", "reqres-free-v1")

				.when()

				.delete("https://reqres.in/api/users/" + id)
				// .jsonPath().getInt("id");
				.then().statusCode(204).log().all();

	}

}
