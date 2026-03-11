package Resassured.Resassured;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;

public class PathAndQueryParameter {

	@Test
	public void testParameter() {
		given().header("x-api-key", "reqres-free-v1")

				.pathParam("userPath", "users")

				.queryParam("page", 2)
				// .queryParam("id", 7)
				.when().get("https://reqres.in/api/{userPath}")

				.then().statusCode(200).log().all();
	}

}
