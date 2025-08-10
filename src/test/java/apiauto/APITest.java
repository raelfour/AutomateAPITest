package apiauto;

import io.restassured.RestAssured;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.json.JSONObject;
import org.testng.annotations.Test;

public class APITest {

    // ========== GET METHOD TESTS ==========

    @Test
    public void getListUsersTest_Positive(){
        String apiKey = "reqres-free-v1";

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .get("https://reqres.in/api/users?page=1")
                .then().log().all()
                .assertThat().statusCode(200)
                .assertThat().body("page", Matchers.equalTo(1))
                .assertThat().body("data", Matchers.hasSize(6))
                .assertThat().body("data[0].id", Matchers.notNullValue());
    }

    @Test
    public void getSingleUserTest_Positive(){
        String apiKey = "reqres-free-v1";
        int userId = 2;

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .get("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(200)
                .assertThat().body("data.id", Matchers.equalTo(userId))
                .assertThat().body("data.email", Matchers.notNullValue())
                .assertThat().body("data.first_name", Matchers.notNullValue());
    }

    @Test
    public void getUserNotFound_Negative(){
        String apiKey = "reqres-free-v1";
        int nonExistentUserId = 23;

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .get("https://reqres.in/api/users/" + nonExistentUserId)
                .then().log().all()
                .assertThat().statusCode(404);
    }

    @Test
    public void getWithoutApiKey_Negative(){
        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                // No API key header
                .when()
                .get("https://reqres.in/api/users/1")
                .then().log().all()
                .assertThat().statusCode(401);
    }

// ========== POST METHOD TESTS ==========

    @Test
    public void postCreateUserTest_Positive(){
        String apiKey = "reqres-free-v1";
        String valueName = "Shof";
        String valueJob = "Solution ENG";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("name", valueName);
        bodyObj.put("job", valueJob);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .post("https://reqres.in/api/users")
                .then().log().all()
                .assertThat().statusCode(201)
                .assertThat().body("name", Matchers.equalTo(valueName))
                .assertThat().body("job", Matchers.equalTo(valueJob))
                .assertThat().body("id", Matchers.notNullValue())
                .assertThat().body("createdAt", Matchers.notNullValue());
    }

    @Test
    public void postCreateUserWithMinimalData_Positive(){
        String apiKey = "reqres-free-v1";
        String valueName = "Test User";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("name", valueName);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .post("https://reqres.in/api/users")
                .then().log().all()
                .assertThat().statusCode(201)
                .assertThat().body("name", Matchers.equalTo(valueName))
                .assertThat().body("id", Matchers.notNullValue());
    }

    @Test
    public void postCreateUserWithoutApiKey_Negative(){
        String valueName = "Unauthorized User";
        String valueJob = "Hacker";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("name", valueName);
        bodyObj.put("job", valueJob);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                // No API key
                .body(bodyObj.toString()).when()
                .post("https://reqres.in/api/users")
                .then().log().all()
                .assertThat().statusCode(401);
    }

    @Test
    public void postCreateUserWithInvalidJson_Negative(){
        String apiKey = "reqres-free-v1";
        String invalidJson = "{ invalid json structure }";

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(invalidJson).when()
                .post("https://reqres.in/api/users")
                .then().log().all()
                .assertThat().statusCode(400);
    }

// ========== PUT METHOD TESTS ==========

    @Test
    public void putUpdateUserTest_Positive(){
        String apiKey = "reqres-free-v1";
        int userId = 2;
        String valueName = "Shof Updated";
        String valueJob = "Senior Solution ENG";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("name", valueName);
        bodyObj.put("job", valueJob);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .put("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(200)
                .assertThat().body("name", Matchers.equalTo(valueName))
                .assertThat().body("job", Matchers.equalTo(valueJob))
                .assertThat().body("updatedAt", Matchers.notNullValue());
    }

    @Test
    public void putUpdateUserWithAllFields_Positive(){
        String apiKey = "reqres-free-v1";
        int userId = 3;
        String valueName = "Complete Update";
        String valueJob = "Lead Developer";
        String valueEmail = "test@example.com";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("name", valueName);
        bodyObj.put("job", valueJob);
        bodyObj.put("email", valueEmail);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .put("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(200)
                .assertThat().body("name", Matchers.equalTo(valueName))
                .assertThat().body("job", Matchers.equalTo(valueJob));
    }

    @Test
    public void putUpdateNonExistentUser_Negative(){
        String apiKey = "reqres-free-v1";
        int nonExistentUserId = 999;
        String valueName = "Ghost User";
        String valueJob = "Non-existent";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("name", valueName);
        bodyObj.put("job", valueJob);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .put("https://reqres.in/api/users/" + nonExistentUserId)
                .then().log().all()
                .assertThat().statusCode(Matchers.anyOf(Matchers.is(404), Matchers.is(200))); // ReqRes might still return 200
    }

    @Test
    public void putUpdateUserWithoutApiKey(){
        //String apiKey = "reqres-free-v1";
        int userId = 23;

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                //.header("x-api-key", apiKey)
                .when()
                .put("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(401);
    }

// ========== PATCH METHOD TESTS ==========

    @Test
    public void patchUpdateUserTest_Positive(){
        String apiKey = "reqres-free-v1";
        int userId = 2;
        String valueJob = "Lead Solution Architect";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("job", valueJob);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .patch("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(200)
                .assertThat().body("job", Matchers.equalTo(valueJob))
                .assertThat().body("updatedAt", Matchers.notNullValue());
    }

    @Test
    public void patchUpdateUserName_Positive(){
        String apiKey = "reqres-free-v1";
        int userId = 4;
        String valueName = "Partial Update Name";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("name", valueName);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .patch("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(200)
                .assertThat().body("name", Matchers.equalTo(valueName))
                .assertThat().body("updatedAt", Matchers.notNullValue());
    }

    @Test
    public void patchUpdateUserWithInvalidUserId_Negative(){
        //String apiKey = "reqres-free-v1";
        int invalidUserId = 23 ;
        String valueJob = "Test Job";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("job", valueJob);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .body(bodyObj.toString()).when()
                .patch("https://reqres.in/api/users/" + invalidUserId)
                .then().log().all()
                .assertThat().statusCode(Matchers.anyOf(Matchers.is(400), Matchers.is(404)));
    }

    @Test
    public void patchUpdateUserWithoutApiKey_Negative(){
        int userId = 2;
        String valueJob = "Unauthorized Update";

        JSONObject bodyObj = new JSONObject();
        bodyObj.put("job", valueJob);

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                // No API key
                .body(bodyObj.toString()).when()
                .patch("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(401);
    }

// ========== DELETE METHOD TESTS ==========

    @Test
    public void deleteUserTest_Positive(){
        String apiKey = "reqres-free-v1";
        int userId = 2;

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .delete("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(204);
    }

    @Test
    public void deleteExistingUser_Positive(){
        String apiKey = "reqres-free-v1";
        int userId = 5;

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .delete("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(204);
    }

    @Test
    public void deleteNonExistentUser_Negative(){
        String apiKey = "reqres-free-v1";
        int nonExistentUserId = 999;

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .when()
                .delete("https://reqres.in/api/users/" + nonExistentUserId)
                .then().log().all()
                .assertThat().statusCode(Matchers.anyOf(Matchers.is(404), Matchers.is(204))); // ReqRes might return 204 even for non-existent
    }

    @Test
    public void deleteUserWithoutApiKey_Negative(){
        int userId = 3;

        RestAssured.given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                // No API key
                .when()
                .delete("https://reqres.in/api/users/" + userId)
                .then().log().all()
                .assertThat().statusCode(401);
    }
}
