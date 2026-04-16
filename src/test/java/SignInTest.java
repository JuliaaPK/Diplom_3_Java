
import actions.Actions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.praktikum.stellarburgers.pages.MainPage;
import ru.praktikum.stellarburgers.pages.SignInPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SignInTest extends CommonTest {

    @Test
    @DisplayName("Авторизация через кнопку Войти в аккаунт")
    public void signInByButtonSignInAccount() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();

        String actual = mainPage.textOfButtonOrder();
        String expected = "Оформить заказ";

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Авторизация через кнопку Личный кабинет")
    public void signInByButtonPersonalAccount() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickPersonalAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();

        String actual = mainPage.textOfButtonOrder();
        String expected = "Оформить заказ";

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Авторизация через кнопку Войти в форме регистрации")
    public void signInByButtonInRegistrationForm() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.waitUntilButtonVisible();
        signInPage.clickSignUpLink();
        signInPage.clickOnCommonSignInButton();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();

        String actual = mainPage.textOfButtonOrder();
        String expected = "Оформить заказ";

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Авторизация через кнопку Войти в форме восстановления пароля")
    public void signInByButtonInRecoveryPasswordPage() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.clickRecoverPasswordButton();
        signInPage.clickOnCommonSignInButton();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();

        String actual = mainPage.textOfButtonOrder();
        String expected = "Оформить заказ";

        assertEquals(expected, actual);
    }
}