import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.annotations.Test;

public class NotesTest extends BaseTest {

    private void backToHome() throws Exception {

        for (int i = 0; i < 5; i++) {

            if (driver.findElements(
                    AppiumBy.id("it.feio.android.omninotes:id/fab_expand_menu_button"))
                    .size() > 0) {
                return;
            }

            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(1000);
        }
    }

    // =========================
    // CREATE NOTE
    // =========================
    @Test(priority = 1)
    public void createNote() throws Exception {

        backToHome();

        driver.findElement(
                AppiumBy.id("it.feio.android.omninotes:id/fab_expand_menu_button"))
                .click();

        Thread.sleep(2000);

        driver.findElement(
                AppiumBy.id("it.feio.android.omninotes:id/fab_note"))
                .click();

        Thread.sleep(2000);

        driver.findElement(
                AppiumBy.id("it.feio.android.omninotes:id/detail_title"))
                .sendKeys("Testing Appium");

        driver.findElement(
                AppiumBy.id("it.feio.android.omninotes:id/detail_content"))
                .sendKeys("Catatan dibuat otomatis oleh Appium");

        Thread.sleep(2000);

        driver.pressKey(new KeyEvent(AndroidKey.BACK));

        Thread.sleep(3000);

        System.out.println("CREATE NOTE BERHASIL");
    }

    // =========================
    // SEARCH NOTE
    // =========================
    @Test(priority = 2)
    public void searchNote() throws Exception {

        backToHome();

        driver.findElement(
                AppiumBy.accessibilityId("Search"))
                .click();

        Thread.sleep(2000);

        driver.findElement(
                AppiumBy.id("it.feio.android.omninotes:id/search_src_text"))
                .sendKeys("Testing");

        Thread.sleep(1000);

        driver.pressKey(new KeyEvent(AndroidKey.ENTER));

        Thread.sleep(3000);

        // Tutup Search
        if (driver.findElements(
                AppiumBy.id("it.feio.android.omninotes:id/search_cancel"))
                .size() > 0) {

            driver.findElement(
                    AppiumBy.id("it.feio.android.omninotes:id/search_cancel"))
                    .click();

            Thread.sleep(2000);
        } else {
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(2000);
        }

        backToHome();

        System.out.println("SEARCH NOTE BERHASIL");
    }

    // =========================
    // EDIT NOTE
    // =========================
    @Test(priority = 3)
    public void editNote() throws Exception {

        backToHome();

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"Testing\")"))
                .click();

        Thread.sleep(3000);

        driver.findElement(
                AppiumBy.id("it.feio.android.omninotes:id/detail_content"))
                .click();

        Thread.sleep(1000);

        driver.findElement(
                AppiumBy.id("it.feio.android.omninotes:id/detail_content"))
                .sendKeys(" Edit");

        Thread.sleep(2000);

        driver.pressKey(new KeyEvent(AndroidKey.BACK));

        Thread.sleep(3000);

        System.out.println("EDIT NOTE BERHASIL");
    }

    // =========================
    // DELETE NOTE
    // =========================
    @Test(priority = 4)
    public void deleteNote() throws Exception {

        backToHome();

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"Testing\")"))
                .click();

        Thread.sleep(3000);

        driver.findElement(
                AppiumBy.accessibilityId("More options"))
                .click();

        Thread.sleep(2000);

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"Trash\")"))
                .click();

        Thread.sleep(3000);

        System.out.println("DELETE NOTE BERHASIL");
    }
}