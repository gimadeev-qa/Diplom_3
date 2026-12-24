package tests;

import io.qameta.allure.junit4.DisplayName;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.ProfilePage;
import pages.RegisterPage;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseUiTest {

    @Before
    public void prepareUser() {
        createUserViaApi();
    }

    private void loginAndCheck() {
        LoginPage loginPage = new LoginPage(driver);
        assertTrue("Должна быть открыта страница авторизации", loginPage.isOpened());

        loginPage.login(user.getEmail(), user.getPassword());

        MainPage mainPage = new MainPage(driver);
        assertTrue("После входа должна открыться главная для авторизованного пользователя", mainPage.isUserLoggedIn());

        mainPage.clickAccountButton();
        assertTrue("Авторизованный пользователь должен попасть в профиль", new ProfilePage(driver).isOpened());
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginFromMainPageButton() {
        new MainPage(driver).open().clickLoginButton();
        loginAndCheck();
    }

    @Test
    @DisplayName("Вход через кнопку «Личный Кабинет»")
    public void loginFromAccountButton() {
        new MainPage(driver).open().clickAccountButton();
        loginAndCheck();
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginFromRegisterForm() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.clickLogin();
        loginAndCheck();
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginFromForgotPasswordForm() {
        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.open();
        forgotPage.clickLogin();
        loginAndCheck();
    }
}