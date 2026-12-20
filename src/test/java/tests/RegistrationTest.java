package tests;

import io.qameta.allure.junit4.DisplayName;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseUiTest {

    @Test
    @DisplayName("Успешная регистрация")
    public void successfulRegistration() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        LoginPage loginPage = new LoginPage(driver);
        assertTrue("После регистрации должна открыться страница входа", loginPage.isOpened());

        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Зарегистрированный пользователь должен войти в аккаунт", new MainPage(driver).isUserLoggedIn());
    }

    @Test
    @DisplayName("Ошибка для пароля короче 6 символов")
    public void shortPasswordShowsError() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(user.getName(), user.getEmail(), "12345");

        assertTrue(registerPage.isPasswordErrorShown());
    }
}