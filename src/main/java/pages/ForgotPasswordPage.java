package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    private final By loginLink =
            By.xpath("//a[normalize-space()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу восстановления пароля")
    public void open() {
        driver.get(URL + "/forgot-password");
    }

    @Step("Нажать «Войти» в форме восстановления пароля")
    public void clickLogin() {
        click(loginLink);
    }
}