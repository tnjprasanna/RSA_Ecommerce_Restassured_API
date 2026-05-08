package restassuredTest.pojo;

public class OrderDetails {

    private String country;
    private String productOrderedId;

    public void setCountry(String country) {
        this.country = country;
    }

    public void setProductOrderedId(String productOrderedId) {
        System.out.println("Set Product ID Pojo from Orderdetails "+productOrderedId);
        this.productOrderedId = productOrderedId;
    }

    public String getCountry() {
        return country;
    }

    public String getproductOrderedId() {
        return productOrderedId;
    }
}
