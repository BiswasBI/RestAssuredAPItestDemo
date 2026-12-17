

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.payload;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJson {
	
	@Test(dataProvider="BookData")
	public void addBook(String isbn,String aisle) {
		RestAssured.baseURI="http://216.10.245.166";
		String responses=given().log().all().header("Content-Type","application/json")
		.body(payload.AddBookPayload(isbn,aisle))
		.when().post("/Library/Addbook.php")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js=new JsonPath(responses);
		String id=js.get("ID");
		System.out.println(id);
	}
	
	
	@DataProvider(name="BookData")
	public Object[][] getData() {
		return new Object[][] {{"aaa","111"},{"bbb","222"},{"ccc","333"}};
	}

}
