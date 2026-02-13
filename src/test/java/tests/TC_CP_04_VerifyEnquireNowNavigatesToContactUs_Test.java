package tests;

import baseclass.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CompletedProjectsPage;
import pages.ContactUsPage;
import pages.HomePage;

public class TC_CP_04_VerifyEnquireNowNavigatesToContactUs_Test extends BaseTest {

    @Test
    public void TC_CP_04_VerifyEnquireNowNavigatesToContactUs() {

        HomePage homePage = new HomePage(driver);
        homePage.handlePopups();
        homePage.goToCompletedProjects();

        CompletedProjectsPage completedPage = new CompletedProjectsPage(driver);
        Assert.assertTrue(completedPage.isCompletedProjectsPageLoaded(),
                "Completed Projects page not loaded");

        completedPage.goToContactUsPage();

        ContactUsPage contactUsPage = new ContactUsPage(driver);
        Assert.assertTrue(contactUsPage.isContactUsPageLoaded(),
                "Contact page not loaded");
    }
}