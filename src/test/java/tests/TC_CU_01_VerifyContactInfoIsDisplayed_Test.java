package tests;

import baseclass.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CompletedProjectsPage;
import pages.ContactUsPage;
import pages.HomePage;

public class TC_CU_01_VerifyContactInfoIsDisplayed_Test extends BaseTest {

    @Test
    public void TC_CU_01_VerifyContactInfoIsDisplayed() {

        HomePage homePage = new HomePage(driver);
        homePage.handlePopups();
        homePage.goToCompletedProjects();

        CompletedProjectsPage completedPage = new CompletedProjectsPage(driver);
        completedPage.goToContactUsPage();

        ContactUsPage contactUsPage = new ContactUsPage(driver);

        Assert.assertTrue(contactUsPage.isContactUsPageLoaded(),
                "Contact page not loaded");
        Assert.assertTrue(contactUsPage.isContactInfoDisplayed(),
                "Contact info not displayed");
    }
}