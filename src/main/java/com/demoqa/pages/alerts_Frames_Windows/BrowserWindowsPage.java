package com.demoqa.pages.alerts_Frames_Windows;

import org.openqa.selenium.By;

import java.util.Set;

import static utilities.SwitchToUtility.switchToWindow;

public class BrowserWindowsPage extends Alerts_Frames_WindowsPage{

    private By newWindowButton = By.id("windowButton");

    public void clickNewWindowButton() {
        click(newWindowButton);
    }

    public void switchToNewWindow() {
        //1 get the current "main" window handle
        String currentHandle = driver.getWindowHandle();
        System.out.println("Main window id " +currentHandle + "\n");
        //2 get all window handles
        Set<String> allHandles = driver.getWindowHandles();
        System.out.println("# of Open Windows" + allHandles.size());

        for (String handle : allHandles) {
            if (currentHandle.equals(handle)) {
                System.out.println("1st Window ID: " + handle);
            } else {
                //driver.switchTo().window(handle);
                switchToWindow(handle);
                System.out.println("2nd Window ID: " + handle);
            }
        }
        //3 Switch to the new window using window handle
    }

}
