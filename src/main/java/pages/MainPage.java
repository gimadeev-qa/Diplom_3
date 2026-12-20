package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    private final By loginButton =
            By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private final By accountButton =
            By.xpath("//a[starts-with(@href, '/account')]");
    private final By makeOrderButton =
            By.xpath("//button[normalize-space()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    private By tab(String text) {
        return By.xpath(
                "//span[normalize-space()='" + text + "']/parent::div"
        );
    }

    @Step("Открыть главную страницу")
    public MainPage open() {
        driver.get(URL);
        return this;
    }

    @Step("Нажать «Войти в аккаунт»")
    public void clickLoginButton() {
        click(loginButton);
    }

    @Step("Нажать «Личный Кабинет»")
    public void clickAccountButton() {
        click(accountButton);
    }

    @Step("Выбрать вкладку конструктора: {text}")
    public void selectTab(String text) {
        click(tab(text));
    }

    @Step("Проверить, что вкладка активна: {text}")
    public boolean isTabActive(String text) {
        try {
            return wait.until(d ->
                    d.findElement(tab(text))
                            .getAttribute("class")
                            .contains("tab_tab_type_current")
            );
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить, что пользователь авторизован и находится на главной")
    public boolean isUserLoggedIn() {
        try {
            wait.until(ExpectedConditions.urlToBe(URL + "/"));
        } catch (TimeoutException e) {
            return false;
        }
        return isVisible(makeOrderButton);
    }
}