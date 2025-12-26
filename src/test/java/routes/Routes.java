package routes;

public class Routes {

    //Base uri of products
    public  static  final  String BASE_URL ="https://fakestoreapi.com";

    //Products end points

    public static  final String GET_ALL_PRODUCT = "/products";
    public static  final  String GET_PRODUCT_BY_ID = "/products/{id}";
    public static  final String GET_PRODUCT_BY_LIMIT = "/products?limit={limit}";
    public static  final  String GET_PRODUCT_SORTED = "/products?sort={order}";
    public static  final  String GET_ALL_CATEGORIES = "/products/categories";
    public static  final String GET_PRODUCTS_BY_CATEGORY = "/products/category/{category}";
    public static  final  String CREATE_PRODUCT= "/products";
    public static  final  String UPDATE_PRODUCT= "/products/{id}";
    public static  final  String DELETE_PRODUCT = "/products/{id}";


    // Users end points

    public static final String GET_ALL_USERS = "/users";
    public static final String GET_USER_BY_ID = "/users/{id}";
    public static final String GET_USERS_WITH_LIMIT = "/users?limit={limit}";
    public static final String GET_USERS_SORTED = "/users?sort={order}";
    public static final String CREATE_USER = "/users";
    public static final String UPDATE_USER = "/users/{id}";
    public static final String DELETE_USER = "/users/{id}";

    // Carts end points

    public static  final String GET_ALL_CARTS = "/carts";
    public static  final String GET_CARTS_BY_ID = "/carts/{id}";
    public static  final String GET_CARTS_BY_DATE_RANGE="/carts?startdate={startDate}&endDate={endDate}";
    public static final String GET_CARTS_BY_USERID="/carts/user/{userId}";
    public static final String GET_CARTS_BY_USERID_AND_DATE="/carts/user/{id}?startdate={startDate}&enddate={endDate}";
    public static final String GET_CARTS_BY_LIMIT="/carts?limit={limit}";
    public static final String GET_CARTS_SORTED ="/carts?sort={order}";
    public static final String CREATE_CARTS="/carts";
    public static final String UPDATE_CARTS ="/carts/{id}";
    public static final String DELETE_CARTS= "/carts/{id}";

    //User login end points

    public static final String  AUTH_LOGIN = "/auth/login";
}
