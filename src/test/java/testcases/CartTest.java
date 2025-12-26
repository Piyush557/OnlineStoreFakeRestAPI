package testcases;
import Validators.CreateCartValidations;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.openqa.selenium.devtools.v141.network.model.Request;
import org.openqa.selenium.remote.http.Route;
import org.testng.annotations.Test;
import payloads.Payload;
import pojo.Carts;
import pojo.Product;
import routes.Routes;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
public class CartTest extends  BaseClass{

    @Test()
    public  void testGetAllCarts()
    {
        given()
                .when()
                .get(Routes.GET_ALL_CARTS)
                .then()
                .statusCode(200).log().body()
                .body("size()",greaterThan(0));
    }

    @Test
    public void testGetCartByUserId(){
        int cartId = configReader.getIntProperty("cartId");

        given()
                .pathParam("id",cartId)
                .when()
                .get(Routes.GET_CARTS_BY_ID)
                .then()
                .statusCode(200).log().body()
                .body("id",equalTo(cartId));
    }

    @Test
    public void getCartsByDateRange(){
        String startDate = configReader.getProperty("startDate");
        String endDate = configReader.getProperty("endDate");

       Response  response = given()
               .pathParam("startDate",startDate)
               .pathParam("endDate",endDate)
                .when()
                .get(Routes.GET_CARTS_BY_DATE_RANGE)
                .then().statusCode(200).log().body()
                .body("size()",greaterThan(0))
                .extract().response();

       List<String> cartDates = response.jsonPath().getList("date");
      boolean status=   validateCartDateWithInRange(cartDates,startDate,endDate);

        System.out.println("status of date range function is " + status);
        assertThat(status, is(true));

    }

    @Test
    public void testGetUserCart(){
        int userId = configReader.getIntProperty("userId");

        given()
                .pathParam("userId",userId)
                .when()
                .get(Routes.GET_CARTS_BY_USERID)
                .then()
                .statusCode(200).log().body()
                .body("userId",everyItem(equalTo(userId)));
    }

    @Test
    public void testGetCartWithLimit(){

        int limit = configReader.getIntProperty("limit");
        given()
                .pathParam("limit",limit)
                .when()
                .get(Routes.GET_CARTS_BY_LIMIT)
                .then()
                .statusCode(200)
                .body("size()",lessThanOrEqualTo(limit));
    }

    @Test
    public void testGetSortingByDescendingOrder(){

      Response response=  given()
                .pathParam("order","desc")
                .when()
                .get(Routes.GET_CARTS_SORTED)
                .then()
                .statusCode(200).log().body()
                .extract().response();
      List<Integer> ids = response.jsonPath().getList("id",Integer.class);
      boolean status = isSortedDescending(ids);
        System.out.println("Descending list status are " + status);
      assertThat(status,is(true));
    }

    @Test
    public void testGetSortingByAscendingOrder(){
       Response response= given()
                .pathParam("order","asc")
                .when()
                .get(Routes.GET_CARTS_SORTED)
                .then()
                .statusCode(200).log().body()
                .extract().response();

       List<Integer> ids = response.jsonPath().getList("id");
       boolean status = isSortedAscending(ids);
        System.out.println(status);
        assertThat(status,is(true));
    }

    @Test
    public void testCreateCart(){
        Payload payload = new Payload();
        int userId =configReader.getIntProperty("userId");
        Carts requestPayload = payload.cartPayload(userId);


             Response response =    given()
                .contentType(ContentType.JSON)
                .body(requestPayload)
                .when()
                .post(Routes.CREATE_CARTS)
                .then()
                .statusCode(201).log().body()
                .body("id",notNullValue())
                .body("userId",notNullValue())
                .body("products.size()",greaterThan(0))
                .body("products[0].productId",equalTo(requestPayload.getProducts().get(0).getProductId()))
                     .extract().response();



                List<Integer> productList = response.jsonPath().getList("products");
                System.out.println(productList);

                int size = productList.size();
                System.out.println(size);
                Carts cartsResponse = response.as(Carts.class);
                for(int i=0;i<size;i++)
                {
                   assertThat(cartsResponse.getProducts().get(i).getQuantity()
                           ,equalTo(requestPayload.getProducts().get(i).getQuantity()));
                }
    }

    @Test
    public  void testUpdateCart(){
        Payload payload = new Payload();
        int userId =configReader.getIntProperty("userId");
        int cartId = configReader.getIntProperty("cartId");
        Carts requestPayload = payload.cartPayload(userId);

        given().contentType(ContentType.JSON)
                .pathParam("id",cartId)
                .body(requestPayload)
                .when()
                .put(Routes.UPDATE_CARTS)
                .then()
                .statusCode(200)
                .log().body()
                .body("id",notNullValue())
                .body("userId",notNullValue())
                .body("products.size()",equalTo(1));
    }
}
