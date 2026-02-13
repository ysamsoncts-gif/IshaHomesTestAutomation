package tests;

import baseclass.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CompletedProjectsPage;
import pages.HomePage;

public class TC_CP_01_VerifyCompletedProjectsPageLoads_Test extends BaseTest {

    @Test
    public void TC_CP_01_VerifyCompletedProjectsPageLoads() {

        HomePage homePage = new HomePage(driver);
        homePage.handlePopups();
        homePage.goToCompletedProjects();

        CompletedProjectsPage completedPage = new CompletedProjectsPage(driver);
        Assert.assertTrue(completedPage.isCompletedProjectsPageLoaded(),
                "Completed Projects page not loaded");
    }
}