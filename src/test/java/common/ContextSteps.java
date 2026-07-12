package common;

import java.util.HashMap;
import java.util.Map;
import java.time.Duration;
import java.io.File;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import pageObject.ClassroomPage;
import pageObject.StudentPage;
import common.CommonFunctions;
import common.ThreadWebDriver;

public class ContextSteps {
    private final Map<String, Object> scenarioContext = new HashMap<>();

    public void setContext(String key, Object value) {
        scenarioContext.put(key, value);
    }

    public Object getContext(String key) {
        return scenarioContext.get(key);
    }

    CommonFunctions commonFunction = new CommonFunctions();

    @Before
    public void setUp() throws Exception {
        WebDriver driver = null;

        // Create downloads folder if not exists
        File downloadsDir = new File(System.getProperty("user.dir") + File.separator + "downloads");
        if (!downloadsDir.exists()) {
            downloadsDir.mkdirs();
        }

        // Read configuration and test data properties files
        commonFunction.funcReadPropertiesFile("src/main/resources/application.properties");
        commonFunction.funcReadPropertiesFile("src/test/resources/testdata/login.properties");
        commonFunction.funcReadPropertiesFile("src/test/resources/testdata/classroom.properties");
        commonFunction.funcReadPropertiesFile("src/test/resources/testdata/student.properties");

        if (System.getProperty("osName").trim().toLowerCase().contains("windows")
                || System.getProperty("osName").trim().toLowerCase().contains("mac")) {
            
            switch (System.getProperty("browserName")) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();

                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments("--remote-allow-origins=*");
                    
                    // Headless Mode Support
                    String headlessProp = System.getProperty("headless");
                    if (headlessProp != null && headlessProp.trim().equalsIgnoreCase("true")) {
                        chromeOptions.addArguments("--headless=new");
                        chromeOptions.addArguments("--disable-gpu");
                        chromeOptions.addArguments("--window-size=1920,1080");
                    }
                    
                    Map<String, Object> prefs = new HashMap<>();
                    prefs.put("profile.default_content_settings.popups", 0);
                    prefs.put("download.default_directory", downloadsDir.getAbsolutePath());
                    chromeOptions.setExperimentalOption("prefs", prefs);

                    ChromeDriverService driverService = ChromeDriverService.createDefaultService();
                    driver = new ChromeDriver(driverService, chromeOptions);

                    ThreadWebDriver.set(driver);
                    break;
            }

            // Set resolution
            if (driver != null) {
                driver.manage().window().maximize();

                Dimension initial_size = driver.manage().window().getSize();
                int height = initial_size.getHeight();

                if (height < 1080)
                    driver.manage().window().setSize(new Dimension(1920, 1080));
                
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(System.getProperty("objectTimeout"))));
            }
        }
    }

    public WebDriver getDriver() {
        return ThreadWebDriver.get();
    }

    @After
    public void tearDown() throws Exception {
        if (ThreadWebDriver.get() != null) {
            ThreadWebDriver.get().quit();
            ThreadWebDriver.remove();
        }
    }
}
