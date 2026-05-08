package restassuredTest.pojo;

public class CheckoutResponse {

    private ProductData data;
    private String message;

    // Getter and Setter

    public ProductData getData() {
        return data;
    }

    public void setData(ProductData data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
