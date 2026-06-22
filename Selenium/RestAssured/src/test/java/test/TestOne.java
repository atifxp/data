package test;

import org.testng.annotations.Test;
import org.json.simple.JSONObject;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class TestOne  {
    @Test
    public void test_1(){
        baseURI = "https://reqres.in";
        given()
                .header("x-api-key", "reqres_3279b0d032cc408d8dc628c6d3728c29")
                .relaxedHTTPSValidation()
        .when()
                .get("/api/users?page=2")
        .then()
                .statusCode(200)
                .body("data[1].id",equalTo(8));
    }

    @Test
    public void test_2(){
        baseURI = "https://reqres.in";
        JSONObject request= new JSONObject();
        request.put("name","Atif");
        request.put("job","Teacher");

        given()
                .header("Content-Type","application/json")
                .header("x-api-key", "reqres_3279b0d032cc408d8dc628c6d3728c29")
                .relaxedHTTPSValidation()
                .body(request.toJSONString())
        .when()
                .post("/api/users")
        .then()
                .statusCode(201)
                .log().all();
    }
}
