package com.qa.api.schema.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manger.ConfigManger;
import com.qa.api.pojo.User;
import com.qa.api.utils.SchemaValidator;
import com.qa.api.utils.StringUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoRestUserAPISchemaTest extends BaseTest {
	
	
	@Test
	public void getUserAPISchemaTest() {
		
		ConfigManger.set("bearertoken", "409d9dfed53228da594b0e7717a9047e96ebf63b1a52b1842a76e3908ea68a0a");
		
		Response response = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, 
										null, null, AuthType.BEARER_TOKEN, ContentType.ANY);
		Assert.assertTrue(SchemaValidator.validateSchema(response, "schema/getuserschema.json"));
		
	}

	@Test
	public void createUserAPISchemaTest() {
		ConfigManger.set("bearertoken", "409d9dfed53228da594b0e7717a9047e96ebf63b1a52b1842a76e3908ea68a0a");
		
		User user= User.builder().name("api").email(StringUtil.getRandomEmailId()).gender("female").status("active").build();
		
		Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		
		Assert.assertTrue(SchemaValidator.validateSchema(response, "schema/createuserschema.json"));
		
	}
}
