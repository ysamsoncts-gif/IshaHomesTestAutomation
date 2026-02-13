package tests;

import baseclass.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CompletedProjectsPage;
import pages.HomePage;

import java.util.List;

public class TC_CP_02_VerifyCompletedProjectsListNotEmpty_Test extends BaseTest {

    @Test
    public void TC_CP_02_VerifyCompletedProjectsListNotEmpty() {

        HomePage homePage = new HomePage(driver);
        homePage.handlePopups();
        homePage.goToCompletedProjects();

        CompletedProjectsPage completedPage = new CompletedProjectsPage(driver);
        Assert.assertTrue(completedPage.isCompletedProjectsPageLoaded(),
                "Completed Projects page not loaded");

        List<String> names = completedPage.getAllCompletedProjectNames();
        Assert.assertTrue(names.size() > 0,
                "No completed projects found");
    }
}