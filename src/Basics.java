import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*; //for static packages eclipse will not give auto-suggesions
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matcher.*;

import files.payload;

public class Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.baseURI="https://jsonplaceholder.typicode.com";
		String response=given().log().all().header("Content-Type","application/json")
				.body(payload.AddPayload()).when().post("/posts")
				.then().assertThat().statusCode(201).body("title", equalTo("API Testing")).header("Server", "cloudflare").extract().response().asString();
		System.out.println(response);
		JsonPath js=new JsonPath(response);
		String title=js.getString("title");
		System.out.println(title);
		
	}

}
