import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DirectInjectJsonStaticPayloadFile {
	
	@Test
	public void directPayload() throws IOException {
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response=given().header("Content-Type","application/json")
		.body(new String(Files.readAllBytes(Paths.get("C:\\Arpita\\abRestAssuredProjects\\DemoProject\\src\\files\\payloadFile.json"))))
		.when().post("/maps/api/place/add/json?key=qaclick123")
		.then().statusCode(200).extract().response().asString();
		
		JsonPath js=new JsonPath(response);
		String place_id=js.getString("place_id");
		System.out.println(place_id);
	}	

}
