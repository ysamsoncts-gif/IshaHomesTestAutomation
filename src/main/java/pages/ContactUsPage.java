package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utility.PopupHandler;
import utility.WaitUtils;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ContactUsPage {

    private final WebDriver driver;
    private final WaitUtils wait;
    private final PopupHandler popupHandler;
    private final By contactInfoText = By.xpath("//div[@class='elementor-text-editor elementor-clearfix']/p[1]");
    private final By anyEmailElement = By.xpath("//*[contains(text(),'@') and (contains(text(),'.com') or contains(text(),'.in'))]");
    private final By mailtoLink = By.xpath("//a[starts-with(@href,'mailto:')]");
    private final By pageMarker = By.xpath(" //h1[contains(text(),'CONTACT US')]");

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, 20);
        this.popupHandler = new PopupHandler(driver);
    }

    public boolean isContactUsPageLoaded() {
        popupHandler.handleAll();
        return wait.present(pageMarker);
    }
    public boolean isContactInfoDisplayed() {
        popupHandler.handleAll();
        return wait.visibleSafe(contactInfoText);
    }
    public String readContactEmail() {
        popupHandler.handleAll();
        String email = readFromMailto();
        if (email != null) return email;
        email = readFromVisibleText();
        if (email != null) return email;
        return readFromPageSource();
    }

    private String readFromMailto() {
        try {
            List<WebElement> links = driver.findElements(mailtoLink);
            for (WebElement a : links) {
                String href = a.getAttribute("href");
                if (href != null && href.startsWith("mailto:")) {
                    String val = href.replace("mailto:", "").trim();
                    if (isValidEmail(val)) return val;
                }
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private String readFromVisibleText() {
        try {
            if (wait.present(anyEmailElement)) {
                List<WebElement> els = driver.findElements(anyEmailElement);
                for (WebElement e : els) {
                    String text = e.getText();
                    String val = extractFirstEmail(text);
                    if (val != null) return val;
                }
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private String readFromPageSource() {
        try {
            String src = driver.getPageSource();
            String val = extractFirstEmail(src);
            return val;
        } catch (Exception e) {
            return null;
        }
    }

    private String extractFirstEmail(String text) {
        if (text == null) return null;
        Pattern p = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
        Matcher m = p.matcher(text);
        if (m.find()) {
            String val = m.group().trim();
            return isValidEmail(val) ? val : null;
        }
        return null;
    }

    private boolean isValidEmail(String email) {
        if (email == null) return false;
        String e = email.trim();
        return e.contains("@") && e.contains(".") && e.length() >= 6;
    }
}