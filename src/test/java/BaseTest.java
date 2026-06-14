import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.net.URL;

public class BaseTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android");
        options.setAppPackage("it.feio.android.omninotes");
        options.setAppActivity("it.feio.android.omninotes.MainActivity");
        options.setCapability("noReset", true);
        options.setCapability("enforceXPath1", true);
        options.setApp(
            "C:\\Users\\HP\\Downloads\\OmniNotes-playRelease-6.3.1.apk"
        );

        driver = new AndroidDriver(
            new URL("http://127.0.0.1:4723"),
            options
        );

        Thread.sleep(5000);
    }

    @AfterClass
    public void tearDown() {
        if(driver != null){
            driver.quit();
        }
    }
}