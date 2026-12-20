package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.rules.ExternalResource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class DriverFactory extends ExternalResource {

    private WebDriver driver;

    public void init() {
        String browser = System.getProperty("browser", "chrome");
        if ("yandex".equalsIgnoreCase(browser)) {
            initYandex();
        } else {
            initChrome();
        }
    }

    private void initChrome() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        configure();
    }

    private void initYandex() {
        String driverPath = System.getProperty("yandex.driver");
        String binary = System.getProperty("yandex.binary");
        if (driverPath == null || driverPath.isBlank() || binary == null || binary.isBlank()) {
            throw new IllegalStateException(
                    "Для Яндекс.Браузера укажи -Dyandex.driver=<путь к yandexdriver> и -Dyandex.binary=<путь к browser.exe>");
        }
        ChromeOptions options = new ChromeOptions();
        options.setBinary(binary);
        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(new File(driverPath))
                .build();
        driver = new ChromeDriver(service, options);
        configure();
    }

    private void configure() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public WebDriver getDriver() {
        return driver;
    }

    @Override
    protected void before() {
        init();
    }

    @Override
    protected void after() {
        if (driver != null) {
            driver.quit();
        }
    }
}