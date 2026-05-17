package com.automation.pages;

import org.openqa.selenium.By;

public class SymptomCheckerPage extends BasePage {

    private final By symptomChckerButton = By.xpath(
            "//android.widget.Button[@resource-id='com.teckelmedical.demoappweb:id/btn_launch_mediktor_symptom_checker']"
    );

    private final By privacyCheckBox = By.xpath(
            "//android.widget.CheckBox[@text='I have read and accept the Privacy Policy.']"
    );

    private final By termsCheckBox = By.xpath(
            "//android.widget.CheckBox[@text='I have read and understood the Legal Terms and Conditions.']"
    );

    private final By continueButton = By.xpath(
            "//android.widget.Button[@text='Continue']"
    );

    private final By chatInput = By.className(
            "android.widget.EditText"
    );

    private By autocompleteOption(String text) {
        return By.xpath("//android.widget.Button[@content-desc='" +text+"']"); };


    public void pressSymptomCheckerButton() {
        click(symptomChckerButton);
    }

    public void acceptTermsAndConditions() {
        click(privacyCheckBox);
        click(termsCheckBox);
        click(continueButton);
    }

    public void typeSymptom(String symptom) {
        type(chatInput, symptom);
    }

    public boolean isAutocompleteOptionVisible(String expectedText ) {
        return isEnabled(autocompleteOption(expectedText));
    }

}
