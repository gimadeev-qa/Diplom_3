package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить, что открыт профиль (пользователь авторизован)")
    public boolean isOpened() {
        try {
            return wait.until(ExpectedConditions.urlContains("/account/profile"));
        } catch (TimeoutException e) {
            return false;
        }
    }
}