package testcases;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.openqa.selenium.remote.http.Route;
import org.testng.annotations.Test;
import payloads.Payload;
import pojo.Product;
import routes.Routes;

import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.given;

public class ProductTests extends  BaseClass{

    //1- Test to retrieve all products
    @Test
    public void testGetAllProducts(){
        given()
                .when().get(Routes.GET_ALL_PRODUCT)
                .then()
                .statusCode(200)
                .body("size()",greaterThan(0))
                .log().body();
    }

    //2- Test to retrieve product by Id

   @Test(priority = 1)
    public void testGetSingleProductById(){

      int productId =  configReader.getIntProperty("productId");
        given().
                pathParam("id",productId).
                when().get(Routes.GET_PRODUCT_BY_ID)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .log().body();
    }

    //3-> Retrieve the limited number of products
    @Test(priority = 2)
    public void testGetLimitedProduct(){
        given().
                pathParam("limit",3)
                .when().get(Routes.GET_PRODUCT_BY_LIMIT)
                .then()
                .statusCode(200)
                .body("size()", equalTo(3))
                .log().body();
    }
    //4-> Test to retrieve products sorted in descending order
    @Test(priority = 3)
    public void testGetSortedProducts(){
      Response response = given().pathParam("order","desc")
                .when()
                .get(Routes.GET_PRODUCT_SORTED)
                .then().statusCode(200)
                .extract().response();

     List<Integer> productIds = response.jsonPath().getList("id",Integer.class);
     assertThat(isSortedDescending(productIds),is(true));
    }

     @Test(priority = 4)
    public void testGetSortedProductsAscending(){
        Response response = given().pathParam("order","asc")
                .when()
                .get(Routes.GET_PRODUCT_SORTED)
                .then().statusCode(200)
                .log().body()
                .extract().response();

        List<Integer> productIds = response.jsonPath().getList("id",Integer.class);
        assertThat(isSortedAscending(productIds),is(true));
    }

    // 6-> Get products by categories
   @Test(priority = 5)
    public void testGetAllCategories(){
        given()
                .when()
                .get(Routes.GET_ALL_CATEGORIES)
                .then()
                .statusCode(200)
                .body("size()",greaterThan(0)).log().body();
    }

    //7-> Get product by category

    @Test(priority = 6)
    public void testGetProductByCategory(){
        given().pathParam("category","electronics")
                .when()
                .get(Routes.GET_PRODUCTS_BY_CATEGORY)
                .then().statusCode(200)
                .body("size()",greaterThan(0))
                .body("category",everyItem(notNullValue()))
                .body("category",everyItem(equalTo("electronics")))
                .log().body();
    }

    // 8-> Add new product

    @Test(priority = 7)
    public  void testAddNewProduct(){

     Product newProduct =Payload.productPayload();

     int productId =   given()
                .contentType(ContentType.JSON)
                .body(newProduct)
                .when().post(Routes.CREATE_PRODUCT)
                .then().log().body()
                .statusCode(201)
                .body("id",notNullValue())
                .body("title",equalTo(newProduct.getTitle()))
                .extract().jsonPath().getInt("id");
        System.out.println(productId);
    }
//8-> Update the product
    @Test(priority = 8)
    public void testUpdateProduct()
    {
        int productId = configReader.getIntProperty("productId");
        Product updatedPayload =Payload.productPayload();
        given().contentType(ContentType.JSON)
                .body(updatedPayload)
                .pathParam("id",productId)
                .when()
                .put(Routes.UPDATE_PRODUCT)
                .then().statusCode(200)
                .log().body()
                .body("title",equalTo(updatedPayload.getTitle()));
    }

    //10-> Test Delete product

    @Test(priority = 9)
    public  void testDeleteProduct()
    {
        int productId = configReader.getIntProperty("productId");
        given()
                .pathParam("id",productId)
                .when()
                .delete(Routes.DELETE_PRODUCT)
                .then()
                .statusCode(200);
    }
}
