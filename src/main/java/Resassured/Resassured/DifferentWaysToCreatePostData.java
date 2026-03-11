package Resassured.Resassured;
import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;


import java.util.HashMap;

public class DifferentWaysToCreatePostData {
	//using hashmap
	@Test
	public void hashMap()
	{
		HashMap data = new HashMap();
		data.put("name", "nishchitha");
		data.put("PhoneNumber", "123");
		String courses[] = {"c", "c++"};
		data.put("course", courses);
		
		given()
		  .contentType("application/json")
		  .body(data)
		.when()
		.post("http://localhost::3000/students")
		.then()
		.statusCode(201);	
	}
	@Test
	public void jasonObject()
	{
		JSONObject data = new JSONObject();
		data.put("name", "nishchitha");
		data.put("PhoneNumber", "123");
		String courses[] = {"c", "c++"};
		data.put("course", courses);
		
		given()
		  .contentType("application/json")
		  .body(data)
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201);	
	}
	public void usingExternalFile() throws FileNotFoundException
	{
		File fl = new File(".\\external.json");
		FileReader reader = new FileReader(fl);
		JSONTokener jt = new JSONTokener(reader);
		JSONObject data = new JSONObject(jt);
		
		given()
		  .contentType("application/json")
		  .body(data)
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201);	
	}
	public void usingPojoClass()
	{
		pojo_classPostRequest data = new pojo_classPostRequest();
		data.setName("nishchitha");
		data.setPhoneNo("123");
		String courses[] = {"c", "c++"};
		data.setCourse(courses);
		
		given()
		  .contentType("application/json")
		  .body(data.toString())
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201);	
	}

}
