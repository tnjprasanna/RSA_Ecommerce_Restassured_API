package restassuredTest;

import org.apache.commons.lang3.RandomStringUtils;

public class RestUtils {

    public static String getCourseTitle(){
        String generatedString = RandomStringUtils.randomAlphabetic(5);
        return generatedString;
    }

    public static int getCoursePrice(){
       int generatedPrice = Integer.parseInt(RandomStringUtils.randomNumeric(3));
       return generatedPrice;
    }
}
