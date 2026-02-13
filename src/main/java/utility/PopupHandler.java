package utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PopupHandler {

    private final WaitUtils wait;
    private final WebDriver driver;
    private final By commonCloseBtn = By.xpath("//div[@id='indicator-close']");
    private final By chatCloseBtn = By.xpath("//b[contains(text(),'-')]");

    public PopupHandler(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, 5);
    }
    public void handleAll() {
        closeCommonPopupIfAny();
        closeChatIfAny();
    }
    public void closeCommonPopupIfAny() {
        try {
            if (wait.present(commonCloseBtn)) {
                wait.clickable(commonCloseBtn).click();
            }
        } catch (Exception ignored) {
        }
    }
    public void closeChatIfAny() {

     if (wait.present(chatCloseBtn)) {
        wait.clickable(chatCloseBtn).click();
    }
    }
}