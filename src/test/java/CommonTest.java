import actions.Actions;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import ru.praktikum.stellarburgers.pages.Urls;
import user.User;
import user.UserCreator;

public class CommonTest {
    WebDriver driver;
    User user;

    @BeforeAll
    public static void setUrl() {
        RestAssured.baseURI = Urls.BASE_URL;
        RestAssured.config = RestAssuredConfig.config()
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.socket.timeout", 5000)
                        .setParam("http.connection.timeout", 5000));
    }
    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = BrowserFactory.createDriver(browser);
        user = UserCreator.create();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
        Actions.deleteUser(user);
    }
}