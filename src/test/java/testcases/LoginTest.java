package testcases;

import org.testng.annotations.Test;
import Validators.CreateCartValidations;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import payloads.Payload;
import pojo.Carts;
import pojo.Login;
import pojo.Product;
import routes.Routes;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class LoginTest extends BaseClass{

    @Test
    public void testLoginWithInvalidData(){

        Payload payload = new Payload();
        Login requestPayload = payload.loginPayload();

        given()
                .contentType(ContentType.JSON)
                .body(requestPayload)
                .when()
                .post(Routes.AUTH_LOGIN)
                .then()
                .statusCode(401)
                .body(equalTo("username or password is incorrect"));
    }

    @Test
    public  void testLoginWithValidData(){
        String username = configReader.getProperty("username");
        String password = configReader.getProperty("password");

        Login requestPayload = new Login(username,password);

        given()
                .contentType(ContentType.JSON)
                .body(requestPayload)
                .when()
                .post(Routes.AUTH_LOGIN)
                .then()
                .statusCode(201).log().body()
                .body("token", notNullValue());

    }

}
