package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConstructorPage extends CommonPage {
    private static final int SCROLL_DURATION_SECONDS = 5;

    private final By bunsButton = By.xpath(".//span[text() = 'Булки']");

    private final By sauceButton = By.xpath(".//span[text() = 'Соусы']");

    private final By toppingsButton = By.xpath(".//span[text() = 'Начинки']");

    private final By categoryContainer = By.xpath(".//div[contains(@class, 'BurgerIngredients_ingredients__menuContainer')]");

    private final By bunsHeader = By.xpath(".//h2[text() ='Булки']");

    private final By sauceHeader = By.xpath(".//h2[text() ='Соусы']");

    private final By toppingsHeader = By.xpath(".//h2[text() ='Начинки']");

    public ConstructorPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажатие на кнопку Булки")
    public void clickBunsButton() {
        getClickableElement(bunsButton).click();
    }

    @Step("Нажатие на кнопку Соусы")
    public void clickSauceButton() {
        getClickableElement(sauceButton).click();
    }

    @Step("Нажатие на кнопку Начинки")
    public void clickToppingsButton() {
        getClickableElement(toppingsButton).click();
    }

    @Step("Определяем, произошел ли переход на вкладку Соусы")
    public boolean isSauceCategoryOnTop() {
        return isCategoryOnTop(sauceHeader);
    }

    @Step("Определяем, произошел ли переход на вкладку Булки")
    public boolean isBunCategoryOnTop() {
        return isCategoryOnTop(bunsHeader);
    }

    @Step("Определяем, произошел ли переход на вкладку Начинки")
    public boolean isToppingCategoryOnTop() {
        return isCategoryOnTop(toppingsHeader);
    }

    public boolean isCategoryOnTop(By category) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(SCROLL_DURATION_SECONDS));

        try {
            wait.until((ignored) -> {
                Point conatainerPoint = getVisibleElement(categoryContainer).getLocation();
                Point categoryPoint = getVisibleElement(category).getLocation();
                return Math.abs(conatainerPoint.y - categoryPoint.y) < 1;
            });
        } catch (Exception ex) {
            return false;
        }
        return true;
    }
}