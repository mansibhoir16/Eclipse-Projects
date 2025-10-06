package CrudOperations;
import io.restassured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class postcallnew {
	@Test
	public void test() {
		
		JSONObject jsondata = new JSONObject();
		jsondata.put("name", "Mansi");
		jsondata.put("job","QA");
		
		Response putresponse = given().baseUri("https://reqres.in").contentType(ContentType.JSON)
				.header("x-api-key","reqres-free-v1").body(jsondata.toJSONString())
				.when().put("/api/users/2")
				.then().assertThat().statusCode(200).log().all().extract().response();
		
				Assert.assertEquals(putresponse.getStatusCode(), 200);
				
				//Sort Assert
			//	Softassert 
		
				
				//Code for post Request
				
				JSONObject jsondata1 = new JSONObject();
				jsondata1.put("name", "Mansi");
				jsondata1.put("id", "QA");
				
				
				Response postresponse = given().baseUri("https://reqres.in").contentType(ContentType.JSON)
										.header(null).body(jsondata1.toJSONString())
										.when().post("/api/users/2")
										.then().statusCode(201).log().all().extract().response();
				
				long responsetime = postresponse.getTime();
										
					Assert.assertEquals(postresponse.getStatusCode(),201 );
					
					
				/*	{
						  "id": 101,
						  "name": "Mansi Bhoir",
						  "email": "mansi@example.com",
						  "status": "active"
						}
						*/

					Response responseget = given().baseUri("https://reqres.in").contentType(ContentType.JSON)
											.header(null)
											.when().get("/users/101")
											.then().assertThat().statusCode(200).log().all().extract().response();
					String Name = responseget.jsonPath().getString("email");
					Assert.assertEquals(Name, "Mansi Bhoir");
					
}
}
