import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured. *;
import static org.hamcrest.Matchers.*;

public class APIBasics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RestAssured.baseURI= "https://rahulshettyacademy.com";
		String response=given().log().all().queryParam("key", "qaclick123").header("Content-type","application/json")
		.body("{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": -38.383494,\r\n"
				+ "    \"lng\": 33.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"Frontline house\",\r\n"
				+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"shoe park\",\r\n"
				+ "    \"shop\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "").when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope",equalTo( "APP"))
		.header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		System.out.println(response);
		JsonPath js=new JsonPath(response);
		
		//Add place-Update the place with new address-->"GET PLACE" to validate if the new address is present in the response
		
		String placeId=js.getString("place_Id");
		System.out.println(placeId);
		
		//Update Place
		given().log().all().queryParam("key", "qaclick123").headers("Content-type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\"88daa72c20aeac75a1d0aadafaa49be7\",\r\n"
				+ "\"address\":\"70 winter walk, USA\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}\r\n"
				+ "")
		.when().put("maps/api/place/update/json")
		.then().assertThat().statusCode(404).body("msg",equalTo( "Update address operation failed, looks like the data doesn't exists"));
	}

	
	

}
