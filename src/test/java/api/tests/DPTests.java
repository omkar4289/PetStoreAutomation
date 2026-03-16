package api.tests;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;



public class DPTests {
	
	@Test(priority=1,dataProvider="Data", dataProviderClass=DataProviders.class)
	public void getTest(String userid, String username,String Firstname, String Lastname,String email,String password,String phoneno)
	{
		User userpayload=new User();
		userpayload.setId(Integer.parseInt(userid));
		userpayload.setUsername(username);
		userpayload.setFirstname(Firstname);
		userpayload.setLastname(Lastname);
		userpayload.setEmail(email);
		userpayload.setPassword(password);
		userpayload.setPhone(phoneno);
		
		Response response=UserEndpoints.createUser(userpayload);
		Assert.assertEquals(response.getStatusCode(), 200);
				
	}
	
	@Test(priority=2,dataProvider="UserName",dataProviderClass=DataProviders.class)
	public void deleteTest(String username)
	{
		Response response=UserEndpoints.deleteUser(username);
		response.then().log().all();
	}

}
