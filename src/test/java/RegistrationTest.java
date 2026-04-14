import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.praktikum.stellarburgers.pages.MainPage;
import ru.praktikum.stellarburgers.pages.RegistrationPage;
import ru.praktikum.stellarburgers.pages.SignInPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationTest extends CommonTest {

    @Test
    @DisplayName("Успешная регистрация пользователя")
    public void successRegistrationTest() {
        RegistrationPage registrationPage = new RegistrationPage(driver);
        MainPage mainPage = new MainPage(driver);
        SignInPage signInPage = new SignInPage(driver);
        mainPage.init();
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.clickSignUpLink();
        registrationPage.fillFullForm(user.getName(), user.getEmail(), user.getPassword());
        registrationPage.clickSignUpButton();
        signInPage.waitUntilButtonVisible();

        String actual = signInPage.getSignInButtonText();
        String expected = "Войти";

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Появление ошибки при вводе пароля меньше 6 символов")
    public void wrongPasswordErrorWithLengthLessThanSix() {
        RegistrationPage registrationPage = new RegistrationPage(driver);
        MainPage mainPage = new MainPage(driver);
        SignInPage signInPage = new SignInPage(driver);
        mainPage.init();
        mainPage.waitUntilButtonVisible();
        mainPage.clickSignInAccountButton();
        signInPage.clickSignUpLink();
        user.setPassword("123");
        registrationPage.fillFullForm(user.getName(), user.getEmail(), user.getPassword());
        registrationPage.clickSignUpButton();

        String expected = "Некорректный пароль";
        String actual = registrationPage.getTextOfWrongPassword();

        assertEquals(expected, actual);
    }
}