package tests;

import io.qameta.allure.junit4.DisplayName;
import pages.MainPage;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseUiTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void bunsTabIsActive() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.selectTab("Соусы");
        mainPage.selectTab("Булки");

        assertTrue(mainPage.isTabActive("Булки"));
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void saucesTabIsActive() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.selectTab("Соусы");

        assertTrue(mainPage.isTabActive("Соусы"));
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void fillingsTabIsActive() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.selectTab("Начинки");

        assertTrue(mainPage.isTabActive("Начинки"));
    }
}