package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utility.PopupHandler;
import utility.WaitUtils;

public class HomePage {

    private final WebDriver driver;
    private final WaitUtils wait;
    private final PopupHandler popupHandler;

    private final By completedProjectsMenu = By.xpath("//a[contains(normalize-space(), 'Completed Projects')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, 15);
        this.popupHandler = new PopupHandler(driver);
    }
    public void handlePopups() {
        popupHandler.handleAll();
    }

    public void goToCompletedProjects() {
        handlePopups();
        try {
            if (wait.present(completedProjectsMenu)) {
                wait.clickable(completedProjectsMenu).click();

            }
        } catch (Exception ignored) {
        }

    }

}