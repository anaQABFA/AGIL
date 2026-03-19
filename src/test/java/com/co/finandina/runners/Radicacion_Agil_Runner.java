package com.co.finandina.runners;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/radicacion_agil.feature",
    glue = "com.co.finandina.stepdefinitions",
    snippets = SnippetType.CAMELCASE,
    dryRun = false,
    tags = "@prueba"
)
public class Radicacion_Agil_Runner {

}
