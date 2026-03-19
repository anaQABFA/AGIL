package com.co.finandina.stepdefinitions;


import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

public class Hooks {
  private EnvironmentVariables environmentVariable;


  @Managed
  WebDriver Navegador;

  @Before
  public void SetUp(Scenario scenario){
    OnStage.setTheStage(Cast.ofStandardActors());
    OnStage.theActorCalled("User");
    OnStage.theActorInTheSpotlight().can(BrowseTheWeb.with(Navegador));

    String url;

    if (scenario.getSourceTagNames().contains("@backoffice")) {
      url = EnvironmentSpecificConfiguration
              .from(environmentVariable)
              .getProperty("urls.backoffice");
    } else {
      // default
      url = EnvironmentSpecificConfiguration
              .from(environmentVariable)
              .getProperty("urls.portal");
    }

    OnStage.theActorInTheSpotlight()
            .attemptsTo(Open.url(url));
  }
}
