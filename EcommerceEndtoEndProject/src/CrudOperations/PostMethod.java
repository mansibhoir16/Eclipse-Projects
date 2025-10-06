package CrudOperations;
import io.restassured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.json.simple.JSONObject;

import com.fasterxml.jackson.databind.util.JSONPObject;
public class PostMethod {
	public static void main(String[] args) {
		//Post Method
	Response response = given().baseUri("https://reqres.in").contentType(ContentType.JSON)
			.header("x-api-key","reqres-free-v1").body("{\r\n"
					+ "    \"name\": \"morpheus\",\r\n"
					+ "    \"job\": \"leader\"\r\n"
					+ "}").when().post("/api/users")
			.then().assertThat().statusCode(201).log().all().extract().response();
	
	//Put Method
	
	
	Response putresponse = given().baseUri("https://reqres.in").contentType(ContentType.JSON)
							.header("x-api-key","reqres-free-v1").body("{\r\n"
									+ "    \"name\": \"mansi\",\r\n"
									+ "    \"job\": \"Indian resident\"\r\n"
									+ "}")
							.when().put("/api/users/2")
							.then().assertThat().statusCode(200).log().all().extract().response();
	
	//Code to add path query and multiparat in post req
	
	JSONObject jsondata = new JSONObject();
	jsondata.put("Name", "Mansi");
	jsondata.put("Role", "QA");
	
	Response postresponse = given().baseUri("https://reqres.in").contentType(ContentType.JSON)
							.header("accesstoken","token123").queryParam("id", 1)
							.pathParam("page", 2).multiPart("file",new File ("C:/Users/Mansi/Desktop/sample.png")).body(jsondata.toJSONString())
									.when().post("(\"/api/users/2")
									.then().assertThat().statusCode(201).log().all().extract().response();
	
	
	RequestSpecification reqspec = new RequestSpecBuilder().setBaseUri("https://reqres.in")
									.setContentType(ContentType.JSON).build();
	
	
	
	
	
	
	
	}
	
	
	

}
