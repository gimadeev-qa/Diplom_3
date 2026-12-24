package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By name =
            By.xpath("//label[normalize-space()='Имя']/following-sibling::input");
    private final By email =
            By.xpath("//label[normalize-space()='Email']/following-sibling::input");
    private final By password =
            By.xpath("//input[@type='password']");
    private final By submit =
            By.xpath("//button[normalize-space()='Зарегистрироваться']");
    private final By loginLink =
            By.xpath("//a[normalize-space()='Войти']");
    private final By passwordError =
            By.xpath("//p[contains(@class,'input__error') " +
                    "and normalize-space()='Некорректный пароль']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу регистрации")
    public void open() {
        driver.get(URL + "/register");
    }

    @Step("Заполнить форму и нажать «Зарегистрироваться»")
    public void register(String userName, String mail, String pass) {
        type(name, userName);
        type(email, mail);
        type(password, pass);
        click(submit);
    }

    @Step("Нажать «Войти» в форме регистрации")
    public void clickLogin() {
        click(loginLink);
    }

    @Step("Проверить сообщение «Некорректный пароль»")
    public boolean isPasswordErrorShown() {
        return isVisible(passwordError);
    }
}