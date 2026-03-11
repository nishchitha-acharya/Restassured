package Resassured.Resassured;


import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookieValidateTest {
	Response res;
	

	
	@Test(priority=1)
	void getCookie()
	{
		Response res = given()
		.when()
		.get("https://google.com");
		//GET Single Cookie
		String cookieValue = res.getCookie("AEC");
	    System.out.println("cookie value is " +cookieValue);
		//get all cookie
	    Map<String, String> cookies =	res.getCookies();
	    for(String k : cookies.keySet()) {
		String cookie_value = res.getCookie(k);
		System.out.println(k+ "cookie value is " +cookie_value);
		
	}
		
	}
	@Test(priority=2)
	void testCookie()
	{
		given()
		.when()
		.get("https://google.com")
		.then()
		.cookie("AEC", res)
		.log().all();
		
		
		
	}
}
