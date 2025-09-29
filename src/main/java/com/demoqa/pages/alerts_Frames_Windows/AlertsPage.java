package com.demoqa.pages.alerts_Frames_Windows;

import org.openqa.selenium.By;

public class AlertsPage extends Alerts_Frames_WindowsPage{

    private By informationAlertButton = By.id("alertButton");
    private By confiramtionAlertButton = By.id("confirmButton");
    private By confirmationResult = By.id("confirmResult");
    private By promptAlertButton = By.id("promtButton");
    private By promptResult = By.id("promptResult");

    public String getPromptAlertResult() {
        return find(promptResult).getText();
    }

    public void clickPromptAlertButton() {
        click(promptAlertButton);
    }
    public void clickInformationAlertButton() {
        click(informationAlertButton);
    }

    public void clickConfirmationAlertButton() {
        click(confiramtionAlertButton);
    }

    public String getConfirmationResult() {
        return find(confirmationResult).getText();
    }
}
