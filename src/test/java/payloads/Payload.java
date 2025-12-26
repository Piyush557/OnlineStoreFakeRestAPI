package payloads;

import com.github.javafaker.Faker;
import pojo.*;

import java.text.SimpleDateFormat;
import java.util.*;

public class Payload {
    private  static  final Faker faker = new Faker();
    private  static  final String[] categories ={"electronics","furniture","clothing","books","beauty"};
    private  static final Random random = new Random();


   public static Product productPayload(){
       String name = faker.commerce().productName();
       Double price = Double.parseDouble(faker.commerce().price());
       String description = faker.lorem().sentence();
       String imageURL = "https://i.pravatar.cc/100";
       String category = categories[random.nextInt(categories.length)];
       return  new Product(name,description,imageURL,category,price);
    }

    //Users Payload
    public static Users userPayload()
    {
        String firstName =faker.name().firstName();
        String lastName = faker.name().lastName();
        Name name = new Name(firstName,lastName);

        //Location
        String lat = faker.address().latitude();
        String lng = faker.address().longitude();

        Geolocation geolocation = new Geolocation(lat,lng);

        String city = faker.address().city();
        String street = faker.address().streetName();
        int number = random.nextInt(100);
        String zipcode = faker.address().zipCode();

        Address address = new Address(city,street,number,zipcode,geolocation);

        //
        String emailAddress=faker.internet().safeEmailAddress();
        String username = faker.name().username();
        String password = faker.internet().password();
        String phoneNumber = faker.phoneNumber().cellPhone();

        Users userData = new Users(emailAddress,username,password,name,address,phoneNumber);
        return  userData;

    }

    public  Carts cartPayload(int userId){

       List<ProductCarts> products = new ArrayList<>();
       int productId = random.nextInt(100);
       int quantity = random.nextInt(10)+1;

       ProductCarts cartProduct =  new ProductCarts(productId,quantity);
       products.add(cartProduct);



        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        String date =dateFormat.format(new Date());

       Carts carts = new Carts(userId,date,products);
       return  carts;
    }

    public Login loginPayload(){
       String username = faker.name().username();
       String password = faker.internet().password();

       Login login = new Login(username,password);
       return login;
    }

}
