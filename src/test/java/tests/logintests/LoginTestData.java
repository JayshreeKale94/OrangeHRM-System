package tests.logintests;

import org.testng.annotations.DataProvider;

public class LoginTestData {
    @DataProvider(name="userData")
    public Object[][] getLoginData(){
        return new Object[][]{{"Admin","admin123"},{"abc","xyz"},{"123","456"}};
    }
    @DataProvider(name="userData1")
    public Object[][] getLoginData1() {
        return new Object[][]{{"Admin", "admin123"}};
    }
}
