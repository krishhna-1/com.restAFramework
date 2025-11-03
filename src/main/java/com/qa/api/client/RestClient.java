package com.qa.api.client;

import java.util.Map;

import com.qa.api.constants.AuthType;
import com.qa.api.exceptons.APIException;
import com.qa.api.manager.ConfigManager;

import static io.restassured.RestAssured.expect;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RestClient {
	//define response specifications
	private ResponseSpecification responseSpec200=expect().statusCode(200);
	private ResponseSpecification responseSpec201=expect().statusCode(201);
	private ResponseSpecification responseSpec400=expect().statusCode(400);
	private ResponseSpecification responseSpec200or201=expect().
			statusCode(anyOf(equalTo(200), equalTo(201)));
	private ResponseSpecification responseSpec200or404=expect().
			statusCode(anyOf(equalTo(200), equalTo(404)));

	private RequestSpecification setupRequest(String baseUrl, 
			AuthType authType, ContentType contentType) {
		RequestSpecification request = RestAssured.given()
				.log().all()
				.baseUri(baseUrl).contentType(contentType)
				.accept(contentType);

		switch (authType) {
		case BEARER_TOKEN:
			request.header("Authorization", "Bearer " + ConfigManager
					.get("gorest_bearertoken"));
			System.out.println("token is "+ConfigManager.get("gorest_bearertoken"));
			break;
		case OAUTH2:
			request.header("Authorization", "Bearer " + "sm tokn");
			break;
		case BASIC_AUTH:
			request.header("Authorization", "Basic " + "sm tokn");
			break;
		case API_KEY:
			request.header("x-api-key", "api key");
			break;
		case NO_AUTH:
			System.out.println("auth isnt required");
			break;

		default:
			System.out.println("This auth isnt supported plz pas rit auth");
			throw new APIException("===INVALID AUTH===");

		}
		return request;
	}
	
	private void applyParams(RequestSpecification request,Map<String,String> queryParams,
			Map<String,String> pathParams) {
		if(queryParams !=null) {
			request.queryParams(queryParams);
		}
		if(pathParams !=null) {
			request.pathParams(pathParams);
		}
		
	}
	
	public Response get(String baseUrl,String endPoint,
			Map<String,String> queryParams,
			Map<String,String> pathParams,
			AuthType authType,
			ContentType contentType) {
		RequestSpecification request=setupRequest(baseUrl, authType, contentType);
		applyParams(request, queryParams, pathParams);
		Response response= request.get(endPoint).then().spec(responseSpec200or404).
		extract().response();
		response.prettyPrint();
		return response;
		
	}
	
	public <T>Response post(String baseUrl,String endPoint, T body,
			Map<String,String> queryParams,
			Map<String,String> pathParams,
			AuthType authType,
			ContentType contentType) {
		RequestSpecification request=setupRequest(baseUrl, authType, contentType);
		applyParams(request, queryParams, pathParams);
		Response response=request.body(body).post(endPoint).then().spec(responseSpec200or201).
					extract().response();
		return response;
	
	}

}
