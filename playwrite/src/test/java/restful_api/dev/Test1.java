package restful_api.dev;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

public class Test1 {
    @Test
    public void test1(){
        RestAssured.baseURI = "https://api.restful-api.dev";
        given().header("Content-Type","application/json").when().get("/objects/7").then().log().all()
                .assertThat().statusCode(200)
                .assertThat().time(lessThan(5000L))
                .assertThat().header("content-type","application/json").header("connection","keep-alive");

    }

}
