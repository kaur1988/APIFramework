package com.qa.api.gorest.tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manger.ConfigManger;
import com.qa.api.pojo.User;
import com.qa.api.utils.StringUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest extends BaseTest {

	private String tokenId;
	
	@BeforeClass
	public void setUpToken() {
		
		tokenId="409d9dfed53228da594b0e7717a9047e96ebf63b1a52b1842a76e3908ea68a0a";
		ConfigManger.set("bearertoken", tokenId);
	}
	
	@DataProvider
	public Object[][] getUserData(){
		return new Object[][] {
			{"Priya","female","active"},
			{"Raman","male","active"},
			{"Tom","male","active"},
		};
	}
	
	@Test(dataProvider = "getUserData")
	public void createAUserTest(String name, String gender, String status) {
		User user = new User(null,name,StringUtil.getRandomEmailId(),gender,status);
		Response response= restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null,AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), name);
		Assert.assertEquals(response.jsonPath().getString("gender"), gender);
		Assert.assertEquals(response.jsonPath().getString("status"), status);
		Assert.assertNotNull(response.jsonPath().getString("id"));
	}
	
	
	@Test
	public void createAUserWithJsonStringTest() {
		
		String emailId = StringUtil.getRandomEmailId();
		
		String userJson="{\r\n"
				+ "\"name\": \"Raman\",\r\n"
				+ "\"gender\": \"male\",\r\n"
				+ "\"email\": \""+emailId+"\",\r\n"
				+ "\"status\": \"active\"\r\n"
				+ "}";
		Response response= restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, userJson, null, null,AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), "Raman");
		Assert.assertNotNull(response.jsonPath().getString("id"));
	}
	
	@Test(enabled=false)
	public void createAUserWithJsonFileTest() {
		String emailId = StringUtil.getRandomEmailId();
	//File userFile =new File("./src/test/resource/jsons/user.json");
		//convert the json file content to String 
		String rawJson = null;
		try {
			rawJson = new String(Files.readAllBytes(Paths.get("./src/test/resource/jsons/user.json")));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String updatedJson = rawJson.replace("{{email}}", emailId);
		Response response= restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, updatedJson, null, null,AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), "Tam");
		Assert.assertNotNull(response.jsonPath().getString("id"));
	}
	
}
