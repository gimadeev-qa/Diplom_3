package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By email =
            By.xpath("//label[normalize-space()='Email']/following-sibling::input");
    private final By password =
            By.xpath("//input[@type='password']");
    private final By submit =
            By.xpath("//button[normalize-space()='Войти']");
    private final By title =
            By.xpath("//h2[normalize-space()='Вход']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Войти под пользователем {mail}")
    public void login(String mail, String pass) {
        type(email, mail);
        type(password, pass);
        click(submit);
    }

    @Step("Проверить, что открыта страница входа")
    public boolean isOpened() {
        try {
            wait.until(ExpectedConditions.urlContains("/login"));
        } catch (TimeoutException e) {
            return false;
        }
        return isVisible(title);
    }
}