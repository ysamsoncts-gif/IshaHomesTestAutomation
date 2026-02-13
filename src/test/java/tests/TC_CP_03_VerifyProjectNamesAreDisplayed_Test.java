package tests;

import baseclass.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CompletedProjectsPage;
import pages.HomePage;

import java.util.List;

public class TC_CP_03_VerifyProjectNamesAreDisplayed_Test extends BaseTest {

    @Test
    public void TC_CP_03_VerifyProjectNamesAreDisplayed() {

        HomePage homePage = new HomePage(driver);
        homePage.handlePopups();
        homePage.goToCompletedProjects();

        CompletedProjectsPage completedPage = new CompletedProjectsPage(driver);

        List<String> names = completedPage.getAllCompletedProjectNames();
        Assert.assertTrue(names.size() > 0, "No completed projects found");

        for (String name : names) {
            Assert.assertNotNull(name, "Project name is null");
            Assert.assertTrue(name.trim().length() > 0, "Project name is empty");
        }

        completedPage.printTotalAndFirstFive(names);
    }
}