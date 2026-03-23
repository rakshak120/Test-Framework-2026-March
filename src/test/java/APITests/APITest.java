package APITests;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APITest {

    public static void main(String[] args) {

        Response res = RestAssured.get("https://reqres.in/api/users/2");

        System.out.println(res.getStatusCode());
        System.out.println(res.getBody().asString());
    }
}