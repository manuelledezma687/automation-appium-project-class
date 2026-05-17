package com.automation.steps;

import com.automation.pages.SymptomCheckerPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommonSteps {

    private final SymptomCheckerPage symptomCheckerPage = new SymptomCheckerPage();

    @Given("the user goes to Home App")
    public void  userGoesToApp(){
        // TODO
    }

    @Then("the user can see Home App succesfully")
    public void  userCanSeeTheApp(){
        // TODO
    }

    @And("the user press Symptom checker Options")
    public void  userPressSCOptions(){
        symptomCheckerPage.pressSymptomCheckerButton();
    }

    @And("the user accepts terms and conditions")
    public void  userAcceptsTerms(){
       symptomCheckerPage.acceptTermsAndConditions();
    }

    @When("the user types {string} in symptoms chat")
    public void  userTypeSymptom(String symptom){
        symptomCheckerPage.typeSymptom(symptom);
    }

    @Then("the user can see the message {string} in autocomplete")
    public void  userCanSeeMessageFromAutocomplete(String expectedText) {
        assertTrue(
                symptomCheckerPage.isAutocompleteOptionVisible(expectedText),
                "The message is not in the screen"
        );
    }
}
