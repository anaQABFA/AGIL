package com.co.finandina.runners;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/inicio_sesion.feature",
    glue = "com.co.finandina.stepdefinitions",
    snippets = SnippetType.CAMELCASE,
    dryRun = false,
    tags = "@prueba"
)
public class Inicio_Sesion_Runner {

}
