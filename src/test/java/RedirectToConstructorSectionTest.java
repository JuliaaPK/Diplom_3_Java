import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.praktikum.stellarburgers.pages.ConstructorPage;
import ru.praktikum.stellarburgers.pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RedirectToConstructorSectionTest extends CommonTest {

    @Test
    @DisplayName("Переход на вкладку Соусы")
    public void redirectToSauce() {
        MainPage mainPage = new MainPage(driver);
        ConstructorPage constructorPage = new ConstructorPage(driver);
        mainPage.init();
        mainPage.waitUntilButtonVisible();
        constructorPage.clickSauceButton();

        boolean actual = constructorPage.isSauceCategoryOnTop();

        assertTrue(actual);
    }

    @Test
    @DisplayName("Переход на вкладку Начинки")
    public void redirectToToppings() {
        MainPage mainPage = new MainPage(driver);
        ConstructorPage constructorPage = new ConstructorPage(driver);
        mainPage.init();
        mainPage.waitUntilButtonVisible();
        constructorPage.clickToppingsButton();

        boolean actual = constructorPage.isToppingCategoryOnTop();

        assertTrue(actual);
    }

    @Test
    @DisplayName("Переход на вкладку Булки")
    public void redirectToBuns() {
        MainPage mainPage = new MainPage(driver);
        ConstructorPage constructorPage = new ConstructorPage(driver);
        mainPage.init();
        mainPage.waitUntilButtonVisible();
        constructorPage.clickToppingsButton();
        constructorPage.clickBunsButton();

        boolean actual = constructorPage.isBunCategoryOnTop();

        assertTrue(actual);
    }
}