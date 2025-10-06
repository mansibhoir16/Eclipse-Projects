package EcommClasses;

import io.restassured.*;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import Utils.LoginPayload;
import Utils.LoginResponse;
import Utils.Order;
import Utils.orderdetails;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class EcommLoginTest {

	public static void main(String[] args) {
		// Login to website
		// Create Request Specifcation to hold the base uri and content type using
		// specbuilder
		RequestSpecification Req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();

		// Create instance of loginpayload class to set the body values
		LoginPayload reqbody = new LoginPayload();
		reqbody.setUserEmail("apiuser@gmail.com");
		reqbody.setUserPassword("Apiuser@12345");

		RequestSpecification RequestLogin = given().log().all().spec(Req).body(reqbody);
		LoginResponse loginresponse = RequestLogin.when().post("/api/ecom/auth/login").then().extract().response()
				.as(LoginResponse.class);
		String token = loginresponse.getToken();
		String userid = loginresponse.getUserId();

		// Add Product
		RequestSpecification addproductreq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).build();

		RequestSpecification Addproduct = given().log().all().spec(addproductreq).param("productName", "querty")
				.param("productAddedBy", "685912a80e7068d398270cd5").param("productCategory", "fashion")
				.param("productSubCategory", "shirts").param("productPrice", "11500")
				.param("productDescription", "Adidas Original").param("productFor", "women")
				.multiPart("productImage", new File("C:\\Users\\hp\\Downloads\\Laptop.jpg"));

		String Addproductresponse = Addproduct.when().post("/api/ecom/product/add-product").then().log().all().extract()
				.response().asPrettyString();

		JsonPath js = new JsonPath(Addproductresponse);
		String productid = js.get("productId");

		// Place order for the added product

		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).build();

		// Create instance of orderdetails class
		orderdetails OrderDetails = new orderdetails();

		OrderDetails.setCountry("India");
		OrderDetails.setProductOrderedId(productid);

		// Create Arraylist of Orderdetails
		List<orderdetails> orderdetailList = new ArrayList<orderdetails>();
		orderdetailList.add(OrderDetails);

		// Create Instance of Order
		Order order = new Order();
		order.setOrders(orderdetailList);

		RequestSpecification CreateOrderreq = given().spec(req).contentType(ContentType.JSON).body(order);
		String CreateOrderResponse = CreateOrderreq.when().post("/api/ecom/order/create-order").then().log().all()
				.extract().response().asString();
		System.out.println(CreateOrderResponse);


		
		

		// View Order Details

		
		  RequestSpecification ViewOrderreq = new
		  RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader(
		  "Authorization", token).build();
		  
			/*
			 * RequestSpecification responsevieworders =
			 * given().log().all().spec(ViewOrderreq).pathParam("productId", productId);
			 * responsevieworders.when().get(
			 * "/api/ecom/order/get-orders-details?id={productId}").then().log().all().
			 * extract().response().asPrettyString();
			 */

	}

}
