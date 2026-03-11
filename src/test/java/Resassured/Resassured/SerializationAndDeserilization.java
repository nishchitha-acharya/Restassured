/*package Resassured.Resassured;

//import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

//public class SerializationAndDeserilization {
	
	
	
//@Test 
//public void serialization() throws JsonProcessingException

	pojo_nish pg = new pojo_nish();
	pg.setName("nishchitha acharya");
	pg.setJob("QA engineer");
	ObjectMapper map = new ObjectMapper();
	String jsonData = map.writerWithDefaultPrettyPrinter().writeValueAsString(pg);
	System.out.println(jsonData);
	
			
	
	
	/*given()

	.contentType("application/json").body(pg).header("x-api-key", "reqres-free-v1")

	.when()

	.post("https://reqres.in/api/users/")
	
	.then().statusCode(200).log().all();*/
/*

//json-pojo
//@Test
/*public void Deserialization() throws JsonProcessingException 
{
	String[] json_data = 
			
		    {
				 "name": "nishchitha acharya" ,
				"job" : "QA engineer"  
				}";
	
	
	
	pojo_nish pg = new pojo_nish();
	pg.setName("nishchitha acharya");
	pg.setJob("QA engineer");
	ObjectMapper map = new ObjectMapper();
	String jsonData = map.writerWithDefaultPrettyPrinter().writeValueAsString(pg);
	System.out.println(jsonData);
	
			
	
	
	/*given()

	.contentType("application/json").body(pg).header("x-api-key", "reqres-free-v1")

	.when()

	.post("https://reqres.in/api/users/")
	
	.then().statusCode(200).log().all();
}
*/