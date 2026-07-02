package api.test;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPointsFromProperties;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserFromPropertiesTest {
    Faker faker;
    User userPayload;
    public Logger logger;
    @BeforeClass
    public void setUp() {
        faker = new Faker();
        userPayload = new User();
        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUserName(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password(5, 10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());

        //logs
        logger = LogManager.getLogger(this.getClass());
    }

    @Test(priority = 1)
    public  void testPostUser() {
        logger.info("***************Creating User******************");
        Response res = UserEndPointsFromProperties.createUser(userPayload);
        res.then()
                .log().all();
        Assert.assertEquals(res.getStatusCode(), 200);
        logger.info("***************User is created******************");
    }

    @Test(priority = 2, dependsOnMethods = {"testPostUser"})
    public void testGetUserByName() {
        logger.info("***************Reading User******************");
        Response res = UserEndPointsFromProperties.readUser(userPayload.getUserName());
        res.then()
                .log().all();
        Assert.assertEquals(res.getStatusCode(), 200);
        logger.info("***************User is read******************");
    }

    @Test(priority = 3)
    public void testUpdateUserByName() {
        logger.info("***************Updating User******************");
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());

        Response res = UserEndPointsFromProperties.updateUser(userPayload.getUserName(), userPayload);
        res.then()
                .log().all();
        Assert.assertEquals(res.getStatusCode(), 200);

        // Check if the updated data is correct
        Response resAfterUpdate = UserEndPointsFromProperties.readUser(userPayload.getUserName());
        resAfterUpdate.then()
                .log().all();
        Assert.assertEquals(resAfterUpdate.getStatusCode(), 200);
        logger.info("***************User is updated******************");
    }

    @Test(priority = 4)
    public void testDeleteUserByName() {
        logger.info("***************Deleting User******************");
        Response res = UserEndPointsFromProperties.deleteUser(userPayload.getUserName());
        res.then()
                .log().all();
        Assert.assertEquals(res.getStatusCode(), 200);
        logger.info("***************User is deleted******************");
    }
}
