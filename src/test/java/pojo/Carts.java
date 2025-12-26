package pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Carts {

    private  int userId;
    private String date;
    private List<ProductCarts> products;

    public Carts(){

    }

    public Carts(int userId, String date, List<ProductCarts> products){
        this.date=date;
        this.userId= userId;
        this.products = products;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<ProductCarts> getProducts() {
        return products;
    }

    public void setProducts(List<ProductCarts> products) {
        this.products = products;
    }




}
