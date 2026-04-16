import actions.Actions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.praktikum.stellarburgers.pages.MainPage;
import ru.praktikum.stellarburgers.pages.PersonalAccountPage;
import ru.praktikum.stellarburgers.pages.SignInPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RedirectToPagesTest extends CommonTest {

    @Test
    @DisplayName("Переход в личный кабинет")
    public void redirectToPersonalAccountPage() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();
        mainPage.clickPersonalAccountButton();
        personalAccountPage.waitUntilProfileVisible();

        String expected = "Профиль";
        String actual = personalAccountPage.getTextButtonProfile();

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Переход на главную страницу из личного кабинета через кнопку Конструктор")
    public void redirectToMainPageFromPersonalAccountByConstructor() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();
        mainPage.clickPersonalAccountButton();
        personalAccountPage.waitUntilProfileVisible();
        mainPage.clickConstructorButton();
        mainPage.waitUntilMakeOrderButtonVisible();

        String actual = mainPage.textOfButtonOrder();
        String expected = "Оформить заказ";

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Переход на главную страницу из личного кабинета через Логотип StellarBurgers")
    public void redirectToMainPageFromPersonalAccountByStellarBurgersLogo() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();
        mainPage.clickPersonalAccountButton();
        personalAccountPage.waitUntilProfileVisible();
        mainPage.clickStellarBurgerLogo();
        mainPage.waitUntilMakeOrderButtonVisible();

        String actual = mainPage.textOfButtonOrder();
        String expected = "Оформить заказ";

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Переход на страницу авторизации через кнопку Выход в личной кабинете")
    public void redirectToSignInPageByButtonOut() {
        SignInPage signInPage = new SignInPage(driver);
        MainPage mainPage = new MainPage(driver);
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        mainPage.init();
        Actions.userRegistration(user);
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.waitUntilButtonVisible();
        signInPage.fillFullForm(user.getEmail(), user.getPassword());
        signInPage.clickSignInButton();
        mainPage.waitUntilMakeOrderButtonVisible();
        mainPage.clickPersonalAccountButton();
        personalAccountPage.waitUntilProfileVisible();
        personalAccountPage.clickOutButton();
        signInPage.waitUntilButtonVisible();

        String actual = signInPage.getSignInButtonText();
        String expected = "Войти";

        assertEquals(expected, actual);
    }
}