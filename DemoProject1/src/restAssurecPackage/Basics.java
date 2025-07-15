package restAssurecPackage;

import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class Basics {

	public static void main(String[] args) {
		//AddPlace working as expected 
		
		/*
		 * Given - All the input fields 
		 * When - HTTP method& resources 
		 * Then - validate the response
		 */

		//AddPlace 
		
		io.restassured.RestAssured.baseURI = "https://rahulshettyacademy.com";
		String response = io.restassured.RestAssured.given().log().all().queryParam("key", "qaclick123")
		.header("Content-Type","application/json")
		.body("{\r\n"
				+ "    \"location\":{\n"
				+ "        \"lat\":-38.383494,\n"
				+ "        \"lng\":33.427362\n"
				+ "    },\n"
				+ "    \"accuracy\":50,\n"
				+ "    \"name\":\"Rahul Shetty Academy\",\n"
				+ "    \"phone_number\":\"(+91)983 893 3937\",\n"
				+ "    \"address\":\"29,side layout,cohen 09\",\n"
				+ "    \"types\":[\n"
				+ "        \"shoe park\",\n"
				+ "        \"shop\"\n"
				+ "    ],\n"
				+ "    \"website\":\"http://rahulshettyacademy.com\",\n"
				+ "    \"language\":\"French-IN\"\n"
				+ "}").when().post("maps/api/place/add/json")
		.then().assertThat().log().all().statusCode(200).body("scope", equalTo("APP"))
		.header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		JsonPath js = new JsonPath(response);//He takes care of parsing the response
		String place_id_value = js.getString("place_id");
		
		System.out.println(place_id_value);
		
		//Update Place by using the above Place_id 
		
		String new_address = "Summer walker 750";
		
		io.restassured.RestAssured.given().log().all().queryParam("key", "qaclick")
		.header("Content-Type","application/son").body("{\n"
				+ "    \"place_id\":\""+place_id_value+"\",\n"
				+ "    \"address\":\""+new_address+"\",\n"
				+ "    \"key\":\"qaclick123\"\n"
				+ "}").when().put("maps/api/place/update/json").then().log().all()
		.statusCode(200).body("msg", equalTo("Address successfully updated" ));
		
		
		//GetPlace
		String response1 = (io.restassured.RestAssured.given().log().all().queryParam("key", "qaclick")
		.queryParam("place_id", ""+place_id_value+"").when().get("maps/api/place/get/json")
		.then().assertThat().log().all().statusCode(200)).extract().response().asString();
		
		JsonPath js1 = new JsonPath(response1);
		String extractedactualaddress = js1.getString("address");
		System.out.println(extractedactualaddress);	
		Assert.assertEquals(""+extractedactualaddress+"", ""+new_address+"");
	
	}

}
