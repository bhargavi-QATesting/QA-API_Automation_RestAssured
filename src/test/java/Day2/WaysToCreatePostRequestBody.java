package Day2;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
/*
 1)using hashmap
 2)using org.json
 3)using POJO class
 4)using external json file data
 */
public class WaysToCreatePostRequestBody {
	
	//@Test(priority=1)
	public void testPostUsingHashmap()
	{
		HashMap data = new HashMap();
		
		data.put("name", "Scott");
		data.put("location", "France");
		data.put("phone", "123456");
		
		String courseArr[]= {"C#","RestAPI"};
		data.put("courses", courseArr);
		
		given()
			.contentType("application/json")
			.body(data)
			
		.when()
			.post("http://localhost:3000/students")
		.then()
			.statusCode(201)
			.body("name",equalTo("Scott"))
			.body("location",equalTo("France"))
			.body("phone",equalTo("123456"))
			.body("courses[0]",equalTo("C#"))
			.body("courses[1]", equalTo("RestAPI"))
			.header("Content-Type","application/json")
			.log().all();
	}
	
	//@Test(priority=1)
	public void testPostUsingorgjson()
	{
		JSONObject data = new JSONObject();
		data.put("name", "Scott");
		data.put("location", "France");
		data.put("phone", "123456");
		
		String courseArr[]= {"C#","RestAPI"};
		data.put("courses", courseArr);
		
		given()
			.contentType("application/json")
			.body(data.toString())
			
		.when()
			.post("http://localhost:3000/students")
		.then()
			.statusCode(201)
			.body("name",equalTo("Scott"))
			.body("location",equalTo("France"))
			.body("phone",equalTo("123456"))
			.body("courses[0]",equalTo("C#"))
			.body("courses[1]", equalTo("RestAPI"))
			.header("Content-Type","application/json")
			.log().all();
	}
	
	//@Test(priority=1)
	public void testPostUsingPOJO()
	{
		Pojo_PostRequest data = new Pojo_PostRequest();
		
		data.setName("Scott");
		data.setLocation("France");
		data.setPhone("123456");
		
		String courseArr[]= {"C#","RestAPI"};
		data.setCourses(courseArr);
		
		given()
			.contentType("application/json")
			.body(data)
			
		.when()
			.post("http://localhost:3000/students")
		.then()
			.statusCode(201)
			.body("name",equalTo("Scott"))
			.body("location",equalTo("France"))
			.body("phone",equalTo("123456"))
			.body("courses[0]",equalTo("C#"))
			.body("courses[1]", equalTo("RestAPI"))
			.header("Content-Type","application/json")
			.log().all();
	}
	
	@Test(priority=1)
	public void testPostUsingExternalJson() throws Exception
	{
		    File f = new File(".\\body.json");
		    FileReader fr = new FileReader(f);

		    JSONTokener jt = new JSONTokener(fr);
		    JSONObject data = new JSONObject(jt);
		
		given()
			.contentType("application/json")
			.body(data.toString())
			
		.when()
			.post("http://localhost:3000/students")
		.then()
			.statusCode(201)
			.body("name",equalTo("Scott"))
			.body("location",equalTo("France"))
			.body("phone",equalTo("123456"))
			.body("courses[0]",equalTo("C#"))
			.body("courses[1]", equalTo("RestAPI"))
			.header("Content-Type","application/json")
			.log().all();
	}
	
	@Test(priority=2)
	void testDelete()
	{
		given()
		
		.when()
			.delete("http://localhost:3000/students/bdb1")
		.then()
			.statusCode(200);
			
	}
}
