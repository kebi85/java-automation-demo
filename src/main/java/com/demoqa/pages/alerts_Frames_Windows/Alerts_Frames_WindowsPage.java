package com.demoqa.pages.alerts_Frames_Windows;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.Browser;

import static utilities.JavaScriptUtility.scrollToElementsJS;

public class Alerts_Frames_WindowsPage extends HomePage {

    private By modalDialogsMenuItem = By.xpath("//li[@id='item-4']/span[text()='Modal Dialogs']");
    private By alertsMenuItem = By.xpath("//li[@id='item-1']/span[text()='Alerts']");
    private By framesMenuItem = By.xpath("//li[@id='item-2']/span[text()='Frames']");
    private By browserWindowsMenuItem = By.xpath("//li[@id='item-0']/span[text()='Browser Windows']");

    public BrowserWindowsPage clickBrowserWindows() {
        scrollToElementsJS(browserWindowsMenuItem);
        click(browserWindowsMenuItem);
        return new BrowserWindowsPage();
    }

    public FramesPage clickFrames() {
        scrollToElementsJS(framesMenuItem);
        click(framesMenuItem);
        return new FramesPage();
    }

    public AlertsPage clickAlerts() {
        scrollToElementsJS(alertsMenuItem);
        click(alertsMenuItem);
        return new AlertsPage();
    }

    public ModalDialogsPage clickModalDialogs() {
        scrollToElementsJS(modalDialogsMenuItem);
        click(modalDialogsMenuItem);
        return new ModalDialogsPage();
    }
}
