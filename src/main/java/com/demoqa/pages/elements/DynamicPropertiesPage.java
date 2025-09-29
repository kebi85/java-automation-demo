package com.demoqa.pages.elements;

import org.openqa.selenium.By;

import static utilities.GetUtilities.getText;
import static utilities.WaitUtility.explicitWaitUntilVisible;
import static utilities.WaitUtility.fluentWaitUntilVisible;

import utilities.WaitUtility.*;

public class DynamicPropertiesPage extends ElementsPage{

    private By visibleAfterButton = By.id("visibleAfter");

    public String getVisibleAfterButtonText() {
        explicitWaitUntilVisible(5,visibleAfterButton);
        String visibleText = getText(visibleAfterButton);
        System.out.println(visibleText);
        return visibleText;
    }
}
