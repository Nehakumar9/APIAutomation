package api.test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DataDrivenTests {

    @Test(priority = 1,dataProvider = "userData" ,dataProviderClass = DataProviders.class)
    public void testPostUser(String userId,String userName,String fNAme, String lName, String useremail, String pwd, String ph){
        User userPayload = new User();
        userPayload.setId(Integer.parseInt(userId));
        userPayload.setUserName(userName);
        userPayload.setFirstName(fNAme);
        userPayload.setLastName(lName);
        userPayload.setEmail(useremail);
        userPayload.setPassword(pwd);
        userPayload.setPhone(ph);

        Response res = UserEndPoints.createUser(userPayload);
        res.then()
                .log().all();
        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 2, dataProvider = "userNames",dataProviderClass = DataProviders.class)
    public void testDeleteUserByName(String userName){
        Response res = UserEndPoints.deleteUser(userName);
                res.then()
                        .log().all();
        Assert.assertEquals(res.getStatusCode(), 200);
    }

}
