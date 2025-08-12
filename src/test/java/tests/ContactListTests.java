package tests;


import base.BaseTest;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;



public class ContactListTests extends BaseTest {

    @Test(priority = 1)
    public void addNewUser() {
        test = extent.createTest("Add New User");

        JSONObject payload = new JSONObject();
        payload.put("firstName", "Test");
        payload.put("lastName", "User");
        payload.put("email", "test@fake.com");
        payload.put("password", "myPassword");

        var response =
            given()
                .contentType(ContentType.JSON)
                .body(payload.toString())
            .when()
                .post("/users")
            .then()
                .statusCode(201)
                .extract().response();

        token = response.jsonPath().getString("token");
        assertThat(token).isNotNull();
    }

    @Test(priority = 2)
    public void getUserProfile() {
        test = extent.createTest("Get User Profile");

        var response =
            given()
                .header("Authorization", "Bearer " + token)
            .when()
                .get("/users/me")
            .then()
                .statusCode(200)
                .extract().response();

        assertThat(response.jsonPath().getString("email")).isEqualTo("test@fake.com");
    }

    @Test(priority = 3)
    public void updateUser() {
        test = extent.createTest("Update User");

        JSONObject payload = new JSONObject();
        payload.put("firstName", "Updated");
        payload.put("lastName", "Username");
        payload.put("email", "test2@fake.com");
        payload.put("password", "myNewPassword");

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(payload.toString())
        .when()
            .patch("/users/me")
        .then()
            .statusCode(200);
    }

    @Test(priority = 4)
    public void loginUser() {
        test = extent.createTest("Login User");

        JSONObject payload = new JSONObject();
        payload.put("email", "test2@fake.com");
        payload.put("password", "myNewPassword");

        var response =
            given()
                .contentType(ContentType.JSON)
                .body(payload.toString())
            .when()
                .post("/users/login")
            .then()
                .statusCode(200)
                .extract().response();

        token = response.jsonPath().getString("token");
        assertThat(token).isNotEmpty();
    }

    @Test(priority = 5)
    public void addContact() {
        test = extent.createTest("Add Contact");

        JSONObject payload = new JSONObject();
        payload.put("firstName", "John");
        payload.put("lastName", "Doe");
        payload.put("birthdate", "1970-01-01");
        payload.put("email", "jdoe@fake.com");
        payload.put("phone", "8005555555");
        payload.put("street1", "1 Main St.");
        payload.put("street2", "Apartment A");
        payload.put("city", "Anytown");
        payload.put("stateProvince", "KS");
        payload.put("postalCode", "12345");
        payload.put("country", "USA");

        var response =
            given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(payload.toString())
            .when()
                .post("/contacts")
            .then()
                .statusCode(201)
                .extract().response();

        contactId = response.jsonPath().getString("_id");
    }

    @Test(priority = 6)
    public void getContactList() {
        test = extent.createTest("Get Contact List");

        given()
            .header("Authorization", "Bearer " + token)
        .when()
            .get("/contacts")
        .then()
            .statusCode(200);
    }

    @Test(priority = 7)
    public void getContact() {
        test = extent.createTest("Get Contact");

        given()
            .header("Authorization", "Bearer " + token)
        .when()
            .get("/contacts/" + contactId)
        .then()
            .statusCode(200);
    }

    @Test(priority = 8)
    public void updateFullContact() {
        test = extent.createTest("Update Full Contact");

        JSONObject payload = new JSONObject();
        payload.put("firstName", "Amy");
        payload.put("lastName", "Miller");
        payload.put("birthdate", "1992-02-02");
        payload.put("email", "amiller@fake.com");
        payload.put("phone", "8005554242");
        payload.put("street1", "13 School St.");
        payload.put("street2", "Apt. 5");
        payload.put("city", "Washington");
        payload.put("stateProvince", "QC");
        payload.put("postalCode", "A1A1A1");
        payload.put("country", "Canada");

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(payload.toString())
        .when()
            .put("/contacts/" + contactId)
        .then()
            .statusCode(200)
            .body("email", org.hamcrest.Matchers.equalTo("amiller@fake.com"));
    }

    @Test(priority = 9)
    public void updatePartialContact() {
        test = extent.createTest("Update Partial Contact");

        JSONObject payload = new JSONObject();
        payload.put("firstName", "Anna");

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(payload.toString())
        .when()
            .patch("/contacts/" + contactId)
        .then()
            .statusCode(200)
            .body("firstName", org.hamcrest.Matchers.equalTo("Anna"));
    }

    @Test(priority = 10)
    public void logoutUser() {
        test = extent.createTest("Logout User");

        given()
            .header("Authorization", "Bearer " + token)
        .when()
            .post("/users/logout")
        .then()
            .statusCode(200);
    }
}
