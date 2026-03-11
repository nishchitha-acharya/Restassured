package Resassured.Resassured;
import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeaderValidation {
	
	@Test
	public void testHeader()
	{
		given()
		.when()
		
		  .get("https://google.com")
		.then()
		.header("Content-type", "text/html; charset=ISO-8859-1")
		.header("Content-Encoding", "gzip")
		.log().all()
		.log().body()
		.log().headers()
		.log().cookies()
		;
		
	}
	@Test
	public void getHeader()
	{
		Response res = given()
		.when()
		
		  .get("https://google.com");
		//get single header
	    String header_single = res.getHeader("Content-type");
		System.out.println("header is " +header_single);
		//get all headers
		Headers header_all =res.getHeaders();
		for(Header header1 : header_all)
		{
		System.out.println(	header1.getName());
		}
		
		
	}
	

}
