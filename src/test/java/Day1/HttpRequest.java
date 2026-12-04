package Day1;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

/*
given()
content type,set cookies,add auth,add param,set headers info etc...

when()  
get,post,put,delete

https://reqres.in/api/users/2 -->get req
https://reqres.in/api/users --> post
{
  "name": "morpheus",
  "job": "leader"
}

https://reqres.in/api/users/2 -->put req
{
  "name": "morpheus",
  "job": "zion resident"
}

https://reqres.in/api/users/userid -->delete

then()
validate status code,extract response,extract header cookies & response body...
*/

public class HttpRequest {
	
	int id;
	
	@Test(priority=1)
	void getUsers()
	{
		given()
		
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(200)
			.body("page",equalTo(2))
			.log().all();
	}
	
	@Test(priority=2)
	void createUser()
	{
		HashMap data = new HashMap();
		data.put("name","bhargavi");
		data.put("job","softwareengineer");
		
		id=given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id");
			
		//.then()
			//.statusCode(201)
			//.log().all();
	}
	
	@Test(priority=3,dependsOnMethods= {"createUser"})
	void updateUser()
	{
		HashMap data = new HashMap();
		data.put("name","bhargavi");
		data.put("job","softwareengineer");
		
		given()
			.contentType("application/json")
			.body(data)
		.when()
			.put("https://reqres.in/api/users/2"+id)
			
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(priority=4)
	void deleteUser()
	{
		given()
		
		.when()
			.delete("https://reqres.in/api/users/"+id)
		.then()
			.statusCode(204)
			.log().all();
	}

}
