package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.net.URL;
import java.time.Duration;

public class BaseTest {
	// ThreadLocal ensures WebDriver is thread-safe for parallel execution
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	protected static ThreadLocal<String> browserName = new ThreadLocal<>();

	@BeforeMethod
	@Parameters({ "browser", "gridUrl" })
	public void setUp(@Optional("chrome") String browser, @Optional("") String gridUrl) throws Exception {
		WebDriver webDriver;

		browserName.set(browser);
		boolean isRemote = gridUrl != null && !gridUrl.isEmpty();

		switch (browser.toLowerCase()) {
		case "firefox":
			FirefoxOptions firefoxOptions = new FirefoxOptions();

			firefoxOptions.addArguments("--headless");

			webDriver = isRemote ? new RemoteWebDriver(new URL(gridUrl), firefoxOptions)
					: new FirefoxDriver(firefoxOptions);
			break;
		case "edge":
			EdgeOptions edgeOptions = new EdgeOptions();
			webDriver = isRemote ? new RemoteWebDriver(new URL(gridUrl), edgeOptions) : new EdgeDriver(edgeOptions);
			break;
		case "chrome":
		default:
			ChromeOptions chromeOptions = new ChromeOptions();
			chromeOptions.addArguments("--headless");

			webDriver = isRemote ? new RemoteWebDriver(new URL(gridUrl), chromeOptions)
					: new ChromeDriver(chromeOptions);
			break;
		}

		driver.set(webDriver);
		getDriver().manage().window().maximize();
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	public static String getBrowserName() {
		return browserName.get();
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	@AfterMethod
	public void tearDown() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
			browserName.remove();
			System.out.println("Browser is closed and resources are cleaned up.");
		}
	}
}