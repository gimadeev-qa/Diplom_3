package tests;

import client.UserClient;
import model.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public abstract class BaseUiTest {

    @Rule
    public DriverFactory driverFactory = new DriverFactory();

    protected WebDriver driver;
    protected User user = User.newUser();

    @Before
    public void setUp() {
        driver = driverFactory.getDriver();
    }

    @After
    public void tearDown() {
        UserClient.deleteIfExists(user);
    }

    protected void createUserViaApi() {
        UserClient.register(user);
    }
}