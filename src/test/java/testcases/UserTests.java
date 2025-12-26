package testcases;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.openqa.selenium.remote.http.Route;
import org.testng.annotations.Test;
import payloads.Payload;
import pojo.Product;
import pojo.Users;
import routes.Routes;

import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.given;
public class UserTests extends BaseClass{

    //1-> Get All Users
   @Test(priority = 1)
    public void testGetAllUsers(){
        given()
                .when()
                .get(Routes.GET_ALL_USERS)
                .then()
                .statusCode(200)
                .log().body()
                .contentType(ContentType.JSON)
                .body("size()",greaterThan(0));
    }

    //2-> Get User by Id

    @Test(priority = 2)
    public  void testGetUserById(){
        int userId= configReader.getIntProperty("userId");
        given()
                .pathParam("id",userId)
                .when()
                .get(Routes.GET_USER_BY_ID)
                .then()
                .log().body()
                .statusCode(200);
    }

    //3-> Fetch limited Users

   @Test(priority = 2)
    public void testGetUserWithLimit(){
        given()
                .pathParam("limit",3)
                .when()
                .get(Routes.GET_USERS_WITH_LIMIT)
                .then().log().body()
                .statusCode(200)
                .body("size()",equalTo(3));
    }

    @Test(priority = 3)
    public void testGetUserWithDescendingOrder(){

       Response response =given()
               .pathParam("order","desc")
               .when()
               .get(Routes.GET_USERS_SORTED)
               .then()
               .statusCode(200).log().body()
               .extract().response();
       List<Integer> userId= response.jsonPath().getList("id", Integer.class);
       assertThat(isSortedDescending(userId),is(true));
    }

    @Test(priority = 3)
    public void testGetUserWithAscendingOrder(){
        Response response =given()
                .pathParam("order","asc")
                .when()
                .get(Routes.GET_USERS_SORTED)
                .then()
                .statusCode(200).log().body()
                .extract().response();
        List<Integer> userId= response.jsonPath().getList("id", Integer.class);

        assertThat(isSortedAscending(userId),is(true));
    }

    @Test(priority = 1)
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateNewUser(){

      Users newUser= Payload.userPayload();

      int userId= given().contentType(ContentType.JSON)
               .body(newUser)
               .when()
               .post(Routes.CREATE_USER)
               .then().log().body()
               .statusCode(201)
               .body("id",notNullValue())
               .extract().jsonPath().getInt("id");
        System.out.println("New User Id -> "+userId);
    }

    @Test(priority = 1)
    public void testUpdateNewUser(){

        Users updateUser= Payload.userPayload();
        int userId= configReader.getIntProperty("userId");

                given().contentType(ContentType.JSON)
                .pathParam("id",userId)
                .body(updateUser)
                .when()
                .put(Routes.UPDATE_USER)
                .then().log().body()
                .statusCode(200)
                .body("username",equalTo(updateUser.getUsername()))
                .body("name.lastName",equalTo(updateUser.getName().getLastName()))
                .body("address.geolocation.lat",equalTo(updateUser.getAddress().getGeolocation().getLat()))
                .body("address.geolocation.lng",equalTo(updateUser.getAddress().getGeolocation().getLng()));
    }

    @Test(priority = 1)
    public void testDeleteUser()
    {
        int userId = configReader.getIntProperty("userId");
        given()
                .pathParam("id",userId)
                .when()
                .delete(Routes.DELETE_USER)
                .then()
                .statusCode(200);
    }

}
