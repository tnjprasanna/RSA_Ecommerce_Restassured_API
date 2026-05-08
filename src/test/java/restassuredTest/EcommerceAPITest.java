package restassuredTest;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import restassuredTest.pojo.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import static io.restassured.RestAssured.given;

public class EcommerceAPITest {

    private static final Logger log = LoggerFactory.getLogger(EcommerceAPITest.class);

    public static void main (String args[]){

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUserEmail("prasannav@gmail.com");
        loginRequest.setUserPassword("Test@123");

        System.out.println("===================Login Product==========================");
        RequestSpecification reqSpecLogin = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON).build();

        RequestSpecification loginPost = given().log().all().spec(reqSpecLogin).contentType(ContentType.JSON).body(loginRequest);

        LoginResponse loginResponse = loginPost.when().post("/api/ecom/auth/login").then().log().all().extract()
                                        .response().as(LoginResponse.class);

        String loginToken = loginResponse.getToken();
        String loginUserId = loginResponse.getUserId();
        String message = loginResponse.getMessage();

        System.out.println("loginToken: "+loginToken);
        System.out.println("loginUser: "+loginUserId);
        System.out.println("message: "+message);

        //Add Product
        System.out.println("===================Add New Product==========================");
        RequestSpecification addProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", loginToken).build();

        RequestSpecification addProductData = given().log().all().spec(addProductBaseReq)
                .param("productName","pwMSG1")
                .param("productAddedBy",loginUserId)
                .param("productCategory","fashion")
                .param("productSubCategory","shirts")
                .param("productPrice","11500")
                .param("productDescription","Addias Originals")
                .param("productFor","women")
                .multiPart("productImage",new File("D:/pw2.png"));


        String addProductResponse = addProductData.when().post("/api/ecom/product/add-product")
                                    .then().log().all().extract().response().asString();

        JsonPath jsonPath = new JsonPath(addProductResponse);
        String productId = jsonPath.get("productId");
        System.out.println(productId);

        //add to cart
        System.out.println("===================Add to Cart==========================");

        Product product = new Product();
        product.set_id(productId);
        product.setProductName("MyPhone 13 pro");
        product.setProductCategory("electronics");
        product.setProductSubCategory("mobiles");
        product.setProductPrice(55000);
        product.setProductDescription("Orange phone");
        product.setProductImage("https://rahulshettyacademy.com/api/ecom/uploads/productImage_1778132782356.png");
        product.setProductRating("0");
        product.setProductTotalOrders("0");
        product.setProductStatus(true);
        product.setProductFor("women");
        product.setProductAddedBy("admin");
        product.set__v(0);

        // Create Parent Object
        AddToCartRequest addToCartRequest = new AddToCartRequest();

        // Set Parent Fields
        addToCartRequest.set_id("688500206f585eb60d457217");

        // Set Nested Product Object
        addToCartRequest.setProduct(product);

        RequestSpecification reqSpecAddToCartBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", loginToken)
                .setContentType(ContentType.JSON).build();

        RequestSpecification addToCartPost = given().log().all().spec(reqSpecAddToCartBase)
                //.multiPart("productImage",new File("D:/pw2.png"))
                .contentType(ContentType.JSON)
                .body(addToCartRequest);

        String addToCartStrResp = addToCartPost.when().post("/api/ecom/user/add-to-cart")
                .then().log().all().extract().response().asString();
        System.out.println(addToCartStrResp);
        JsonPath addToCartResp = new JsonPath(addToCartStrResp);
        String msgAddToCart = addToCartResp.getString("message");
        Assert.assertEquals(msgAddToCart,"Product Added To Cart");

        //Click Checkout

        CheckoutResponse checkoutResponse = new CheckoutResponse();

        System.out.println("===================Click Checkout==========================");

        RequestSpecification reqSpecCheckoutBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", loginToken)
                .setContentType(ContentType.JSON).build();

        RequestSpecification checkoutGet = given().log().all().spec(reqSpecCheckoutBase)
                //.multiPart("productImage",new File("D:/pw2.png"))
                .contentType(ContentType.JSON)
                .body(checkoutResponse);

        checkoutGet.when().get("/api/ecom/product/get-product-detail/"+productId)
                .then().log().all().extract().response().as(CheckoutResponse.class);



        System.out.println("===================Create Order==========================");

        // Create OrderDetails Object
        OrderDetails orderDetails = new OrderDetails();

        orderDetails.setCountry("India");
        orderDetails.setProductOrderedId(productId);

        // Add to List
        List<OrderDetails> listOfOrder = new ArrayList<>();

        listOfOrder.add(orderDetails);

        // Create Orders Object
        Orders orders = new Orders();

        orders.setOrders(listOfOrder);

        // Request Specification
        RequestSpecification createOrderBaseReq =
                new RequestSpecBuilder()
                        .setBaseUri("https://rahulshettyacademy.com")
                        .addHeader("Authorization", loginToken)
                        .setContentType(ContentType.JSON)
                        .build();

        // Send Request
        String orderResponse =

                given()
                        .log().all()
                        .spec(createOrderBaseReq)
                        .body(orders)

                        .when()
                        .post("/api/ecom/order/create-order")

                        .then()
                        .log().all()
                        .extract().response().asString();

        System.out.println("orderResponse = " + orderResponse);

    }
}
