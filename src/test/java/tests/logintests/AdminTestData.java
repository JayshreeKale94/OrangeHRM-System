package tests.logintests;

import org.testng.annotations.DataProvider;

public class AdminTestData {
    @DataProvider(name="userdata")
    public Object[][] getLoginData1() {
        return new Object[][]{{"Admin", "admin123"}};
    }

}
