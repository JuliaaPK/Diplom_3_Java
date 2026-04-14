package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonPage {
    WebDriver driver;

    private static final int DEFAULT_DURATION_SECONDS = 15;

    private final By commonEmailField = By.xpath(".//label[contains(text(), 'Email')]/following-sibling::input");

    private final By commonPasswordField = By.xpath(".//label[contains(text(), 'Пароль')]/following-sibling::input");

    private final By commonSignInButton = By.xpath(".//a[text() = 'Войти']");

    public CommonPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ввод данных в поле Email")
    public void fillEmailField(String email) {
        getVisibleElement(commonEmailField).sendKeys(email);
    }

    @Step("Ввод данных в поле Password")
    public void fillPasswordField(String password) {
        getVisibleElement(commonPasswordField).sendKeys(password);
    }

    @Step("Нажатие на кнопку Войти")
    public void clickOnCommonSignInButton() {
        getClickableElement(commonSignInButton).click();
    }

    @Step("Ожидание появления элемента на странице")
    public WebElement getVisibleElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_DURATION_SECONDS));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElement(locator);
    }

    @Step("Ожидание возможности кликнуть по элементу")
    public WebElement getClickableElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_DURATION_SECONDS));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        return driver.findElement(locator);
    }

    @Step("Ожидание загрузки страницы")
    public void toUrlWithRetriesAndWait(String url, By testLocator, int waitSeconds, int retries) {
        while (retries > 0) {
            retries--;
            driver.get(url);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));

            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(testLocator));
                return;
            } catch (Exception ignored) {}
        }

        throw new RuntimeException(String.format("Url '%s' wasn't loaded.", url));
    }
}