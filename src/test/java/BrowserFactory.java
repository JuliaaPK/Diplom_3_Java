import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserFactory {
    public static WebDriver createDriver(String browserName) {
        switch (browserName.toLowerCase()) {
            case "yandex":
                String path = "C:/WebDriver/bin/yandexdriver.exe";
                System.setProperty("webdriver.chrome.driver", path);
                return new ChromeDriver();

            case "chrome":
                return new ChromeDriver();

            default:
                throw new RuntimeException(String.format("Browser '%s' not supported.", browserName));
        }
    }
}