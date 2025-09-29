package part3_4.com.demoqa.tests.part4.dynamicWait;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

import static org.testng.AssertJUnit.assertEquals;

@Test
public class DynamicWaitTests extends BaseTest {

    public void testVisibleAfterButtonText() {
        var dynamicPage = homePage.goToElements().clickDynamicProperties();
        String actualText = dynamicPage.getVisibleAfterButtonText();
        String expectedText = "Visible After 5 Seconds";
        Assert.assertEquals(actualText,expectedText,"\n actual and expected text do not mattch \n");
    }

    public void testProgressbar() {
        var progressBarPage = homePage.goToWidgets().clickProgressBar();
        progressBarPage.clickStartButton();
        String actualValue = progressBarPage.getProgressValue();
        String expectedValue = "100%";
        AssertJUnit.assertTrue(actualValue.contains(expectedValue));

    }
}
