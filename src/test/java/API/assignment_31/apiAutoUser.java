package DipakKumar.assignment_31;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.json.Json;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;

public class apiAutoUser {
    String baseUrl="https://api-with-bugs.practicesoftwaretesting.com";
    String email="john.vance14@example.com";
    String password="SecurePass987!";
    String token;
    Integer userId;
    @BeforeMethod
    public void userRegistration(){
        RestAssured.baseURI=baseUrl;
        RequestSpecification spec = RestAssured.given();
        spec.header("Content-Type","application/json");
        HashMap<String, Object> hm = new HashMap<>();
        hm.put("first_name","John");
        hm.put("last_name","Vance");
        hm.put("address","452 Oak Avenue, Apt 4B");
        hm.put("city","Seattle");
        hm.put("state","Washington");
        hm.put("country","United States");
        hm.put("postcode","98101");
        hm.put("phone","5550192834");
        hm.put("dob","1988-11-23");
        hm.put("email",email);
        hm.put("password",password);


        Json json = new Json();
        spec.body(json.toJson(hm));
        Response response1 = spec.post("/users/register");
        System.out.println(response1.getStatusCode());
        System.out.println(response1.getStatusLine());
        System.out.println(response1.body().asPrettyString());
        Assertions.assertThat(response1.getStatusCode()).isEqualTo(201);
        JsonPath path = response1.jsonPath();
        userId = path.get("id");

    }
    @Test
    public void userLogin(){

        RestAssured.baseURI=baseUrl;
        RequestSpecification spec = RestAssured.given();
        spec.header("Content-Type","application/json");
        HashMap<String, Object> hm = new HashMap<>();
        hm.put("email",email);
        hm.put("password",password);


        Json json2 = new Json();
        spec.body(json2.toJson(hm));
        Response response2 = spec.post("/users/login");
        System.out.println(response2.getStatusCode());
        System.out.println(response2.getStatusLine());
        System.out.println(response2.body().asPrettyString());
        Assertions.assertThat(response2.getStatusCode()).isEqualTo(200);

        JsonPath path = response2.jsonPath();
        token = path.get("access_token");
        System.out.println(token);




    }

    @AfterMethod
    public void retriveSpecificUser(){

        RestAssured.baseURI=baseUrl;
        RequestSpecification spec = RestAssured.given();
        spec.header("Authorization","Bearer "+token);

        //users/{userId}
        Response response3= spec.get("/users/"+userId);
        System.out.println(response3.getStatusCode());
        System.out.println(response3.getStatusLine());
        System.out.println(response3.body().asPrettyString());


    }
}
