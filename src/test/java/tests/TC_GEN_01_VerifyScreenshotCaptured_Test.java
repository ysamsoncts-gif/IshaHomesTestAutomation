package tests;

import baseclass.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CompletedProjectsPage;
import pages.ContactUsPage;
import pages.HomePage;
import utility.ScreenshotUtils;

public class TC_GEN_01_VerifyScreenshotCaptured_Test extends BaseTest {

    @Test
    public void TC_GEN_01_VerifyScreenshotCaptured() {

        HomePage homePage = new HomePage(driver);
        homePage.handlePopups();
        homePage.goToCompletedProjects();

        CompletedProjectsPage completedPage = new CompletedProjectsPage(driver);
        completedPage.goToContactUsPage();

        ContactUsPage contactUsPage = new ContactUsPage(driver);
        Assert.assertTrue(contactUsPage.isContactUsPageLoaded(),
                "Contact page not loaded");

        String screenshotPath = ScreenshotUtils.takeScreenshot(driver, "IshaHomes_Result");
        Assert.assertNotNull(screenshotPath, "Screenshot path is null");

        System.out.println("Screenshot Saved At: " + screenshotPath);
    }
}