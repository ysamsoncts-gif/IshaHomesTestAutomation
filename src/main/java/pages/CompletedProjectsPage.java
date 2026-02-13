package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import utility.PopupHandler;
import utility.WaitUtils;

import java.util.*;

public class CompletedProjectsPage {

    private final WebDriver driver;
    private final WaitUtils wait;
    private final PopupHandler popupHandler;

    private final By pageMarker = By.xpath("//h2[contains(translate(., 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'COMPLETED PROJECTS')]");
    private final By titleCandidates3 = By.xpath("//h2[contains(@class, 'item-title mb-2')]");
    private final By moreMenu = By.xpath("(//a[text()='More'])[1]");
    private final By contactUsDropdown = By.xpath("(//a[text()='Contact Us'])[1]");

    public CompletedProjectsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, 20);
        this.popupHandler = new PopupHandler(driver);
    }

    public boolean isCompletedProjectsPageLoaded() {
        popupHandler.handleAll();
        return wait.present(pageMarker);
    }

    public List<String> getAllCompletedProjectNames() {
        popupHandler.handleAll();
        Set<String> names = new LinkedHashSet<>();
        names.addAll(collectNamesFrom(titleCandidates3));
        List<String> filtered = new ArrayList<>();
        for (String n : names) {
            if (isValidProjectName(n)) filtered.add(n);
        }
        return filtered;
    }

    public int printTotalAndFirstFive(List<String> names) {
        System.out.println("Total Completed Projects: " + names.size());
        int limit = Math.min(5, names.size());
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ") " + names.get(i));
        }
        return names.size();
    }

    public void goToContactUsPage() {
        popupHandler.handleAll();
        try {
            Actions actions = new Actions(driver);
            WebElement moreMenuElement = wait.visible(moreMenu);
            System.out.println("Moving to 'More' menu and clicking to ensure dropdown opens...");
            actions.moveToElement(moreMenuElement).build().perform();
            System.out.println("Clicking 'Contact Us'...");
            wait.clickable(contactUsDropdown).click();

        } catch (Exception e) {
            System.out.println("Standard hover/click failed, trying JavaScript Click as fallback: " + e.getMessage());
            WebElement moreMenuElement = driver.findElement(moreMenu);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", moreMenuElement);
        }
    }
    private List<String> collectNamesFrom(By locator) {
        List<WebElement> els = driver.findElements(locator);
        List<String> list = new ArrayList<>();

        for (WebElement e : els) {
            try {
                String t = e.getText();
                if (t != null) t = t.trim();
                if (t != null && !t.isEmpty()) list.add(t);
            } catch (Exception ignored) {
            }
        }
        return list;
    }
    private boolean isValidProjectName(String text) {
        if (text == null) return false;
        String t = text.trim();
        if (t.length() < 4 || t.length() > 60) return false;
        String upper = t.toUpperCase(Locale.ROOT);
        return upper.startsWith("ISHA");
    }
}