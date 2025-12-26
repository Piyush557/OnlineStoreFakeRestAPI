package testcases;

import org.testng.annotations.Test;
import pojo.Product;
import io.restassured.http.ContentType;
import routes.Routes;

import static org.hamcrest.MatcherAssert.assertThat;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

public class ProductTestDataDriven extends BaseClass {

    @Test(dataProvider = "jsonDataProvider", dataProviderClass = utils.DataProviders.class)
    public void AddNewProduct(Map<String, String> data)
    {
        String title = data.get("title");
        double price  = Double.parseDouble(data.get("price"));
        String category = data.get("category");
        String description = data.get("description");
        String image = data.get("image");

        Product productData = new Product(title,description,image,category,price);
int productId=  given().contentType(ContentType.JSON)
                .body(productData)
                .when()
                .post(Routes.CREATE_PRODUCT)
                .then()
                .statusCode(201)
                .body("id",notNullValue())
                .body("title",equalTo(productData.getTitle()))
                .extract().jsonPath().getInt("id");
        System.out.println("ProductId is ---> "+  productId);

        given().pathParam("id",productId)
                .when()
                .delete(Routes.DELETE_PRODUCT)
                .then().statusCode(200);

        System.out.println("Deleted Product Id" + productId);

    }
}
